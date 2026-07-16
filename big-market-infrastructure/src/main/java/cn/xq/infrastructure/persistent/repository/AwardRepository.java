package cn.xq.infrastructure.persistent.repository;

import cn.bugstack.middleware.db.router.strategy.IDBRouterStrategy;
import cn.xq.domain.award.model.aggregate.GiveOutPrizesAggregate;
import cn.xq.domain.award.model.aggregate.UserAwardRecordAggregate;
import cn.xq.domain.award.model.entity.TaskEntity;
import cn.xq.domain.award.model.entity.UserAwardRecordEntity;
import cn.xq.domain.award.model.entity.UserCreditAwardEntity;
import cn.xq.domain.award.model.vo.AccountStateVO;
import cn.xq.domain.award.repository.IAwardRepository;
import cn.xq.infrastructure.event.EventPublisher;
import cn.xq.infrastructure.persistent.dao.IAwardDao;
import cn.xq.infrastructure.persistent.dao.ITaskDao;
import cn.xq.infrastructure.persistent.dao.IUserAwardRecordDao;
import cn.xq.infrastructure.persistent.dao.IUserCreditAccountDao;
import cn.xq.infrastructure.persistent.dao.IUserRaffleOrderDao;
import cn.xq.infrastructure.persistent.po.Task;
import cn.xq.infrastructure.persistent.po.UserAwardRecord;
import cn.xq.infrastructure.persistent.po.UserCreditAccount;
import cn.xq.infrastructure.persistent.po.UserRaffleOrder;
import cn.xq.infrastructure.persistent.redis.IRedisService;
import cn.xq.types.common.Constants;
import cn.xq.types.enums.ResponseCode;
import cn.xq.types.exception.AppException;
import cn.xq.types.model.Response;
import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.support.TransactionTemplate;

import javax.annotation.Resource;
import java.util.concurrent.TimeUnit;

/**
 * @description: 奖品存储服务
 */
@Slf4j
@Repository
public class AwardRepository implements IAwardRepository {

    @Resource
    private ITaskDao taskDao;

    @Resource
    private IAwardDao awardDao;

    @Resource
    private IUserCreditAccountDao userCreditAccountDao;

    @Resource
    private IUserAwardRecordDao userAwardRecordDao;

    @Resource
    private IUserRaffleOrderDao userRaffleOrderDao;

    @Resource
    private IDBRouterStrategy dbRouter;

    @Resource
    private IRedisService redisService;

    @Resource
    private TransactionTemplate transactionTemplate;

    @Resource
    private EventPublisher eventPublisher;

    @Override
    public void saveUserAwardRecord(UserAwardRecordAggregate userAwardRecordAggregate) {
        UserAwardRecordEntity userAwardRecordEntity = userAwardRecordAggregate.getUserAwardRecordEntity();
        TaskEntity taskEntity = userAwardRecordAggregate.getTaskEntity();
        String userId = userAwardRecordEntity.getUserId();
        Long activityId = userAwardRecordEntity.getActivityId();
        Integer awardId = userAwardRecordEntity.getAwardId();

        UserAwardRecord userAwardRecord = UserAwardRecord.builder()
                .userId(userAwardRecordEntity.getUserId())
                .activityId(userAwardRecordEntity.getActivityId())
                .strategyId(userAwardRecordEntity.getStrategyId())
                .orderId(userAwardRecordEntity.getOrderId())
                .awardId(userAwardRecordEntity.getAwardId())
                .awardTitle(userAwardRecordEntity.getAwardTitle())
                .awardTime(userAwardRecordEntity.getAwardTime())
                .awardState(userAwardRecordEntity.getAwardState().getCode())
                .build();

        Task task = Task.builder()
                .userId(taskEntity.getUserId())
                .messageId(taskEntity.getMessageId())
                .topic(taskEntity.getTopic())
                .message(JSON.toJSONString(taskEntity.getMessage()))
                .state(taskEntity.getState().getCode())
                .build();

        UserRaffleOrder userRaffleOrderReq = UserRaffleOrder.builder()
                .userId(userAwardRecordEntity.getUserId())
                .orderId(userAwardRecordEntity.getOrderId())
                .build();

        try{
            dbRouter.doRouter(userId);
            transactionTemplate.execute(status -> {
                try{
                    // 写入记录
                    userAwardRecordDao.insert(userAwardRecord);
                    // 写入任务
                    taskDao.insert(task);
                    // 更新抽奖单 (将抽奖单更新为已使用)
                    int count = userRaffleOrderDao.updateUserRaffleOrderStateUsed(userRaffleOrderReq);
                    if(1 != count){
                        status.setRollbackOnly();
                        log.error("写入中奖记录，用户抽奖单已经使用过，不可重复抽奖 userId:{} activityId: {}, awardId:{}", userId, activityId, awardId);
                        throw new AppException(ResponseCode.ACTIVITY_ORDER_ERROR.getCode(), ResponseCode.ACTIVITY_ORDER_ERROR.getInfo());
                    }
                    return 1;
                }catch (DuplicateKeyException e){
                    status.setRollbackOnly();
                    log.error("写入中奖记录， 唯一索引冲突 userId:{} activityId: {} awardId: {}", userId, activityId, awardId);
                    throw new AppException(ResponseCode.INDEX_DUP.getCode(), e);
                }
            });
        }finally {
            dbRouter.clear();
        }

        //todo: 这里可以考虑使用线程池优化速度
        try{
            // 发送消息【在事务外执行，如果失败还有任务补偿】
            eventPublisher.publish(task.getTopic(), task.getMessage());
            // 更新数据库记录，task任务表
            taskDao.updateTaskSendMessageCompleted(task);
        }catch (Exception e){
            log.error("写入中奖记录， 发生mq消息失败 userId:{} topic: {}", userId, task.getTopic());
            taskDao.updateTaskSendMessageFail(task);
        }
    }

    @Override
    public String queryAwardConfig(Integer awardId) {
        return awardDao.queryAwardConfigByAwardId(awardId);
    }

    @Override
    public void saveGiveOutPrizesAggregate(GiveOutPrizesAggregate giveOutPrizesAggregate) {
        String userId = giveOutPrizesAggregate.getUserId();
        UserCreditAwardEntity userCreditAwardEntity = giveOutPrizesAggregate.getUserCreditAwardEntity();
        UserAwardRecordEntity userAwardRecordEntity = giveOutPrizesAggregate.getUserAwardRecordEntity();

        // 更新发奖记录
        UserAwardRecord userAwardRecordReq = UserAwardRecord.builder()
                .userId(userId)
                .orderId(userAwardRecordEntity.getOrderId())
                .awardState(userAwardRecordEntity.getAwardState().getCode())
                .build();

        // 更新用户积分 【首次则插入数据】
        UserCreditAccount userCreditAccountReq = UserCreditAccount.builder()
                .userId(userCreditAwardEntity.getUserId())
                .totalAmount(userCreditAwardEntity.getCreditAmount())
                .availableAmount(userCreditAwardEntity.getCreditAmount())
                .accountStatus(AccountStateVO.open.getCode())
                .build();

        RLock lock = redisService.getLock(Constants.RedisKey.ACTIVITY_ACCOUNT_LOCK + userId);
        try{
            lock.lock(3, TimeUnit.SECONDS);
            dbRouter.doRouter(userId);
            transactionTemplate.execute(status -> {
                try{

                    // 更新积分 || 创建积分账户
                    UserCreditAccount userCreditAccount = userCreditAccountDao.queryUserCreditAccount(userCreditAccountReq);
                    if(null == userCreditAccount){
                        userCreditAccountDao.insert(userCreditAccountReq);
                    }else{
                        userCreditAccountDao.updateAddAmount(userCreditAccountReq);
                    }

                    // 更新奖品记录 - 将对应的中奖记录从create更新为completed
                    int updateAwardCount = userAwardRecordDao.updateAwardRecordCompletedState(userAwardRecordReq);
                    if(0 == updateAwardCount){
                        log.warn("更新中奖记录，重复更新拦截 userId:{} giveOutPrizesAggregate:{}", userId, JSON.toJSONString(giveOutPrizesAggregate));
                        status.setRollbackOnly();
                    }
                    return 1;
                }catch (DuplicateKeyException e){
                    status.setRollbackOnly();
                    log.error("更新中奖记录， 唯一索引冲突 userId:{} activityId: {} awardId: {}", userId, userAwardRecordEntity.getActivityId(), userAwardRecordEntity.getAwardId());
                    throw new AppException(ResponseCode.INDEX_DUP.getCode(), e);
                }
            });
        }finally {
            dbRouter.clear();
            lock.unlock();
        }

    }

    @Override
    public String queryAwardKey(Integer awardId) {
        String cacheKey = Constants.RedisKey.AWARD_KEY + awardId;
        String awardKey = redisService.getValue(cacheKey);
        if(null != awardKey){
            return awardKey;
        }
        awardKey = awardDao.queryAwardKeyByAwardId(awardId);
        redisService.setValue(cacheKey, awardKey);
        return awardKey;
    }
}
