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
    boolean assembleLotteryStrategy(Long strategyId);

}
