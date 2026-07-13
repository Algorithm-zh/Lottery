package cn.xq.domain.strategy.service.armory;

import java.util.Date;

/**
 * @description: 实际抽奖的接口
 */
public interface IStrategyDispatch {

    /**
     * 获取策略奖品ID
     *
     * @param strategyId 策略ID
     * @return 奖品ID
     */
    Integer getRandomAwardId(Long strategyId);

    /**
     * 获取策略奖品ID-权重抽奖
     *
     * @param strategyId 策略ID
     * @param ruleWeightValue 权重值
     * @return 奖品ID
     */
    Integer getRandomAwardId(Long strategyId, String ruleWeightValue);


    /**
     * 扣减奖品库存
     *
     * @param strategyId 策略ID
     * @param awardId 奖品ID
     * @param endDateTime 活动结束时间
     * @return 扣减结果
     */
    Boolean subtractionAwardStock(Long strategyId, Integer awardId, Date endDateTime);
}
