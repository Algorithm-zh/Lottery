package cn.xq.domain.strategy.service.rule.chain;

import cn.xq.domain.strategy.service.rule.chain.factory.DefaultChainFactory;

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
    DefaultChainFactory.StrategyAwardVO logic(String userId, Long srategyId);

}
