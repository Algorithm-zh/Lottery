package cn.xq.infrastructure.persistent.dao;

import cn.bugstack.middleware.db.router.annotation.DBRouter;
import cn.bugstack.middleware.db.router.annotation.DBRouterStrategy;
import cn.xq.domain.activity.model.entity.SkuRechargeEntity;
import cn.xq.domain.activity.model.entity.UnpaidActivityOrderEntity;
import cn.xq.infrastructure.persistent.po.RaffleActivityOrder;
import org.apache.ibatis.annotations.Mapper;

/**
* @author R9000P
* @description 针对表【raffle_activity_order(抽奖活动单)】的数据库操作Mapper
* @createDate 2026-07-04 21:09:21
* @Entity generator.domain.RaffleActivityOrder
 * 该表需要分库分表
*/
@Mapper
@DBRouterStrategy(splitTable = true) // 开启分表
public interface IRaffleActivityOrderDao {

    void insert(RaffleActivityOrder raffleActivityOrder);

    @DBRouter
    RaffleActivityOrder queryRaffleActivityOrderByUserId(String userId);


    @DBRouter
    RaffleActivityOrder queryRaffleActivityOrder(RaffleActivityOrder raffleActivityOrderReq);

    int updateOrderCompleted(RaffleActivityOrder raffleActivityOrderReq);

    @DBRouter
    RaffleActivityOrder queryUnpaidActivityOrder(RaffleActivityOrder raffleActivityOrderReq);
}
