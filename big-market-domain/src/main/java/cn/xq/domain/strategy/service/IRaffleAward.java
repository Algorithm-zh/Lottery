package cn.xq.domain.strategy.service;

import cn.xq.domain.strategy.model.entity.StrategyAwardEntity;

import java.util.List;

/**
 * @description: 策略奖品接口
 */
public interface IRaffleAward {

    /**
     * 获取策略奖品列表
     *
     * @param strategyId 策略ID
     * @return 策略奖品列表
     */
    List<StrategyAwardEntity> queryRaffleStrategyAwardList(Long strategyId);

    /**
     * 获取策略奖品列表
     *
     * @param activityId 活动ID
     * @return 策略奖品列表
     */
    List<StrategyAwardEntity> queryRaffleStrategyAwardListByActivityId(Long activityId);
}
