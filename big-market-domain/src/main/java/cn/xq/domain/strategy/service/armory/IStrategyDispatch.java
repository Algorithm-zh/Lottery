package cn.xq.domain.strategy.service.armory;

/**
 * @description: TODO
 */
public interface IStrategyDispatch {

    /**
     * 获取策略奖品ID
     *
     * @param strategyId 策略ID
     * @return 奖品ID
     */
    Integer getRandomAwardId(Long strategyId);

    Integer getRandomAwardId(Long strategyId, String ruleWeightValue);
}
