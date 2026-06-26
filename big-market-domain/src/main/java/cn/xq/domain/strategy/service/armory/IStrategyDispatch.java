package cn.xq.domain.strategy.service.armory;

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
}
