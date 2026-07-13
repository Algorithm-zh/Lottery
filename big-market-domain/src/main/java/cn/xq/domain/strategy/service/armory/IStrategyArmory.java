package cn.xq.domain.strategy.service.armory;

/**
 * @description: 策略装配工厂
 */
public interface IStrategyArmory {

    /**
     * 装配抽奖策略配置【触发的时机可以为活动审核通过后进行调用】
     * @param activityId 活动id
     * @return 装配结果
     */
    boolean assembleLotteryStrategyByActiviyId(Long activityId);

    /**
     * 策略装配
     *
     * @param strategyId 策略ID
     */
    boolean assembleLotteryStrategy(Long strategyId);

}
