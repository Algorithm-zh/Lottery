package cn.xq.infrastructure.persistent.dao;


import cn.xq.infrastructure.persistent.po.RaffleActivity;
import org.apache.ibatis.annotations.Mapper;

/**
* @author R9000P
* @description 针对表【raffle_activity(抽奖活动表)】的数据库操作Mapper
* @createDate 2026-07-04 21:08:39
* @Entity generator.domain.RaffleActivity
 * 这个表不需要分库分表
*/
@Mapper
public interface IRaffleActivityDao {
    RaffleActivity queryRaffleActivityByActivityId(Long activityId);

    Long queryStrategyIdByActivityId(Long activityId);

    Long queryActivityIdByStrategyId(Long strategyId);
}
