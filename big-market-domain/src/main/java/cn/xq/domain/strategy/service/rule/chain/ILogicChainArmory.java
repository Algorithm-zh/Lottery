package cn.xq.domain.strategy.service.rule.chain;

/**
 * @description: TODO
 */
public interface ILogicChainArmory {

    /**
     * @description: 添加下一个责任链
     * @param next 下一个责任链
     * @return:
     */
    ILogicChain appendNext(ILogicChain next);

    /**
     * @description: 获取下一个责任链
     * @return:
     */
    ILogicChain next();
}
