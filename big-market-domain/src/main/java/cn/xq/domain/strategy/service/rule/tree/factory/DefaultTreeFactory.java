package cn.xq.domain.strategy.service.rule.tree.factory;

import cn.xq.domain.strategy.model.vo.RuleLogicCheckTypeVO;
import cn.xq.domain.strategy.model.vo.RuleTreeVO;
import cn.xq.domain.strategy.service.rule.tree.ILogicTreeNode;
import cn.xq.domain.strategy.service.rule.tree.factory.engine.IDecisionTreeEngine;
import cn.xq.domain.strategy.service.rule.tree.factory.engine.impl.DecisionTreeEngine;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * @description: 规则树工厂
 */
@Service
public class DefaultTreeFactory {

    private final Map<String, ILogicTreeNode> logicTreeNodeGroup;

    public DefaultTreeFactory(Map<String, ILogicTreeNode> logicTreeNodeGroup) {
        this.logicTreeNodeGroup = logicTreeNodeGroup;
    }

    public IDecisionTreeEngine openLogiceTree(RuleTreeVO ruleTreeVO){
        return new DecisionTreeEngine(logicTreeNodeGroup, ruleTreeVO);
    }

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class TreeActionEntity{
        private RuleLogicCheckTypeVO ruleLogicCheckType;
        private StrategyAwardData strategyAwardData;
    }

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class StrategyAwardData{
        /** 抽奖奖品ID - 内部流转使用*/
        private Integer awardId;
        /** 抽奖奖品规则*/
        private String awardRuleValue;
    }
}
