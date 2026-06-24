package cn.xq.domain.strategy.service.armory;

/**
 * @description: 策略装配工厂
 */
public interface IStrategyArmory {

    /**
     * 策略装配
     *
     * @param strategyId 策略ID
     */
    void assembleLotteryStrategy(Long strategyId);

    /**
     * 获取策略奖品ID
     *
     * @param strategyId 策略ID
     * @return 奖品ID
     */
    Integer getRandomAwardId(Long strategyId);
}
