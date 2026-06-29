package cn.xq.domain.strategy.service.rule.chain.impl;

import cn.xq.domain.strategy.service.armory.IStrategyDispatch;
import cn.xq.domain.strategy.service.rule.chain.AbstractLogicChain;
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
    public Integer logic(String userId, Long srategyId) {
        Integer awardId = strategyDispatch.getRandomAwardId(srategyId);
        log.info("抽奖责任链-默认开始 userId: {} strategyId: {} ruleModel: {} awardId: {}", userId, srategyId, ruleModel(), awardId);
        return awardId;
    }

    @Override
    protected String ruleModel() {
        return "default";
    }
}
