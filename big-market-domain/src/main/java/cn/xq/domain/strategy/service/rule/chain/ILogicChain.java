package cn.xq.domain.strategy.service.rule.chain;

/**
 * @description: 责任链接口
 */
public interface ILogicChain extends ILogicChainArmory{

    /**
     * @description: 责任链接口
     * @param userId  用户ID
     * @param srategyId 策略ID
     * @return: 奖品ID
     */
    Integer logic(String userId, Long srategyId);

}
