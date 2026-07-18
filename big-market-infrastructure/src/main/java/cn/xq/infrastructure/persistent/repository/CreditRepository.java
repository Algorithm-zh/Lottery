package cn.xq.infrastructure.persistent.repository;

import cn.bugstack.middleware.db.router.annotation.DBRouter;
import cn.bugstack.middleware.db.router.annotation.DBRouterStrategy;
import cn.bugstack.middleware.db.router.strategy.IDBRouterStrategy;
import cn.xq.domain.award.model.vo.AccountStateVO;
import cn.xq.domain.credit.model.aggregate.TradeAggregate;
import cn.xq.domain.credit.model.entity.CreditAccountEntity;
import cn.xq.domain.credit.model.entity.CreditOrderEntity;
import cn.xq.domain.credit.model.entity.TaskEntity;
import cn.xq.domain.credit.repository.ICreditRepository;
import cn.xq.infrastructure.event.EventPublisher;
import cn.xq.infrastructure.persistent.dao.ITaskDao;
import cn.xq.infrastructure.persistent.dao.IUserCreditAccountDao;
import cn.xq.infrastructure.persistent.dao.IUserCreditOrderDao;
import cn.xq.infrastructure.persistent.po.Task;
import cn.xq.infrastructure.persistent.po.UserCreditAccount;
import cn.xq.infrastructure.persistent.po.UserCreditOrder;
import cn.xq.infrastructure.persistent.redis.IRedisService;
import cn.xq.types.common.Constants;
import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.support.TransactionTemplate;

import javax.annotation.Resource;
import java.util.concurrent.TimeUnit;

/**
 * @description: TODO
 */
@Repository
@Slf4j
public class CreditRepository implements ICreditRepository {

    @Resource
    private IUserCreditOrderDao userCreditOrderDao;

    @Resource
    private IUserCreditAccountDao userCreditAccountDao;

    @Resource
    private ITaskDao taskDao;

    @Resource
    private IRedisService redisService;

    @Resource
    private IDBRouterStrategy dbRouter;

    @Resource
    private EventPublisher eventPublisher;

    @Resource
    private TransactionTemplate transactionTemplate;

    @Override
    public void saveUserCreditTradeOrder(TradeAggregate tradeAggregate) {
        String userId = tradeAggregate.getUserId();
        CreditAccountEntity creditAccountEntity = tradeAggregate.getCreditAccountEntity();
        CreditOrderEntity creditOrderEntity = tradeAggregate.getCreditOrderEntity();
        TaskEntity taskEntity = tradeAggregate.getTaskEntity();

        // 积分账户
        UserCreditAccount userCreditAccountReq = UserCreditAccount.builder()
                .userId(userId)
                .totalAmount(creditAccountEntity.getAdjustAmount())
                .accountStatus(AccountStateVO.open.getCode())
                .availableAmount(creditAccountEntity.getAdjustAmount())
                .build();

        // 积分订单
        UserCreditOrder userCreditOrderReq = UserCreditOrder.builder()
                .userId(creditOrderEntity.getUserId())
                .orderId(creditOrderEntity.getOrderId())
                .tradeName(creditOrderEntity.getTradeName().getName())
                .tradeType(creditOrderEntity.getTradeType().getCode())
                .tradeAmount(creditOrderEntity.getTradeAmount())
                .outBusinessNo(creditOrderEntity.getOutBusinessNo())
                .build();

        Task task = Task.builder()
                .userId(userId)
                .topic(taskEntity.getTopic())
                .messageId(taskEntity.getMessageId())
                .message(JSON.toJSONString(taskEntity.getMessage()))
                .state(taskEntity.getState().getCode())
                .build();

        RLock lock = redisService.getLock(Constants.RedisKey.USER_CREDIT_ACCOUNT_LOCK + userId + Constants.UNDERLINE + creditOrderEntity.getOutBusinessNo());
        try{
            lock.lock(3, TimeUnit.SECONDS);
            dbRouter.doRouter(userId);
            transactionTemplate.execute(status -> {
                try{
                    log.info("调整账户积分额度开始 userId:{} orderId:{}", userId, creditOrderEntity.getOrderId());
                    // 1. 保存账户积分
                    UserCreditAccount userCreditAccount = userCreditAccountDao.queryUserCreditAccount(userCreditAccountReq);
                    if(null == userCreditAccount){
                        userCreditAccountDao.insert(userCreditAccountReq);
                    }else{
                        userCreditAccountDao.updateAddAmount(userCreditAccountReq);
                    }
                    // 2. 保存账户订单
                    userCreditOrderDao.insert(userCreditOrderReq);
                    // 3. 写入任务
                    taskDao.insert(task);
                }catch (DuplicateKeyException e){
                    log.error("调整账户积分额度 唯一索引冲突 userId:{} orderId:{}", userId, creditOrderEntity.getOrderId(), e);
                    status.setRollbackOnly();
                }catch (Exception e){
                    log.error("调整账户积分额度失败 userId:{} orderId:{}", userId, creditOrderEntity.getOrderId(), e);
                    status.setRollbackOnly();
                }
                return 1;
            });
        }finally {
            dbRouter.clear();
            lock.unlock();
        }

        try{
            // 发送消息【事务外执行，如果失败还有任务补偿】
            eventPublisher.publish(task.getTopic(), task.getMessage());
            // 更新数据库记录，task任务表
            taskDao.updateTaskSendMessageCompleted(task);
            log.info("调整账户积分记录，发送MQ消息完成 userId:{} orderId:{} topic:{}", userId, creditOrderEntity.getOrderId(), task.getTopic());
        }catch (Exception e){
            log.error("调整账户积分记录，发送MQ消息失败 userId:{} topic:{}", userId, task.getTopic(), e);
            taskDao.updateTaskSendMessageFail(task);
        }
    }

    @Override
    public CreditAccountEntity queryUserCreditAccount(String userId) {

        try{
            dbRouter.doRouter(userId);
            UserCreditAccount userCreditAccount = userCreditAccountDao.queryUserCreditAccount(UserCreditAccount
                    .builder()
                    .userId(userId)
                    .build());
            return CreditAccountEntity.builder()
                   .userId(userCreditAccount.getUserId())
                   .adjustAmount(userCreditAccount.getAvailableAmount())
                   .build();
        }finally {
            dbRouter.clear();
        }
    }
}
