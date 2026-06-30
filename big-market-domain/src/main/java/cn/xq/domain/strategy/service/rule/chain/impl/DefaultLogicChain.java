package cn.xq.domain.strategy.service.rule.chain.impl;

import cn.xq.domain.strategy.service.armory.IStrategyDispatch;
import cn.xq.domain.strategy.service.rule.chain.AbstractLogicChain;
import cn.xq.domain.strategy.service.rule.chain.factory.DefaultChainFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * @description: 兜底
 */
@Slf4j
@Component("default")
public class DefaultLogicChain extends AbstractLogicChain {

    @Resource
    protected IStrategyDispatch strategyDispatch;

    @Override
    public DefaultChainFactory.StrategyAwardVO logic(String userId, Long srategyId) {
        Integer awardId = strategyDispatch.getRandomAwardId(srategyId);
        log.info("抽奖责任链-默认开始 userId: {} strategyId: {} ruleModel: {} awardId: {}", userId, srategyId, ruleModel(), awardId);
        return DefaultChainFactory.StrategyAwardVO.builder()
                .awardId(awardId)
                .logicModel(ruleModel())
                .build();
    }

    @Override
    protected String ruleModel() {
        return DefaultChainFactory.LogicModel.RULE_DEFAULT.getCode();
    }
}
