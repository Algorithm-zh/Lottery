package cn.xq.infrastructure.persistent.dao;

import cn.xq.infrastructure.persistent.po.RaffleActivityCount;
import org.apache.ibatis.annotations.Mapper;

/**
* @author R9000P
* @description 针对表【raffle_activity_count(抽奖活动次数配置表)】的数据库操作Mapper
* @createDate 2026-07-04 21:09:04
* @Entity generator.domain.RaffleActivityCount
*/
@Mapper
public interface IRaffleActivityCountDao {

    RaffleActivityCount queryRaffleActivityCountByActivityCountId(Long activityCountId);
}
