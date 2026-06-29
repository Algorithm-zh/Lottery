package cn.xq.domain.strategy.service.rule.filter;

import cn.xq.domain.strategy.model.entity.RuleActionEntity;
import cn.xq.domain.strategy.model.entity.RuleMatterEntity;

/**
 * @description: 抽奖规则过滤接口
 */
public interface ILogicFilter<T extends RuleActionEntity.RaffleEntity> {

    /**
     * 抽奖规则过滤
     *
     * @param ruleMatterEntity 抽奖规则实体
     * @return 过滤结果(就是一个行为)
     */
    RuleActionEntity<T> filter(RuleMatterEntity ruleMatterEntity);
}
