package cn.xq.infrastructure.persistent.repository;

import cn.bugstack.middleware.db.router.annotation.DBRouter;
import cn.bugstack.middleware.db.router.annotation.DBRouterStrategy;
import cn.bugstack.middleware.db.router.strategy.IDBRouterStrategy;
import cn.xq.domain.award.model.vo.AccountStateVO;
import cn.xq.domain.credit.model.aggregate.TradeAggregate;
import cn.xq.domain.credit.model.entity.CreditAccountEntity;
import cn.xq.domain.credit.model.entity.CreditOrderEntity;
import cn.xq.domain.credit.repository.ICreditRepository;
import cn.xq.infrastructure.persistent.dao.IUserCreditAccountDao;
import cn.xq.infrastructure.persistent.dao.IUserCreditOrderDao;
import cn.xq.infrastructure.persistent.po.UserCreditAccount;
import cn.xq.infrastructure.persistent.po.UserCreditOrder;
import cn.xq.infrastructure.persistent.redis.IRedisService;
import cn.xq.types.common.Constants;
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
    private IRedisService redisService;

    @Resource
    private IDBRouterStrategy dbRouter;

    @Resource
    private TransactionTemplate transactionTemplate;

    @Override
    public void saveUserCreditTradeOrder(TradeAggregate tradeAggregate) {
        String userId = tradeAggregate.getUserId();
        CreditAccountEntity creditAccountEntity = tradeAggregate.getCreditAccountEntity();
        CreditOrderEntity creditOrderEntity = tradeAggregate.getCreditOrderEntity();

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

        RLock lock = redisService.getLock(Constants.RedisKey.USER_CREDIT_ACCOUNT_LOCK + userId + Constants.UNDERLINE + creditOrderEntity.getOutBusinessNo());
        try{
            lock.lock(3, TimeUnit.SECONDS);
            dbRouter.doRouter(userId);
            transactionTemplate.execute(status -> {
                try{
                    log.info("调整账户积分额度开始 userId:{} orderId:{}", userId, creditOrderEntity.getOrderId());
                    UserCreditAccount userCreditAccount = userCreditAccountDao.queryUserCreditAccount(userCreditAccountReq);
                    if(null == userCreditAccount){
                        userCreditAccountDao.insert(userCreditAccountReq);
                    }else{
                        userCreditAccountDao.updateAddAmount(userCreditAccountReq);
                    }
                    userCreditOrderDao.insert(userCreditOrderReq);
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
    }
}
