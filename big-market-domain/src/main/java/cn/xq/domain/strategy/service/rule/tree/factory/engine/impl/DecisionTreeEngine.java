package cn.xq.domain.strategy.service.rule.tree.factory.engine.impl;

import cn.xq.domain.strategy.model.vo.RuleLogicCheckTypeVO;
import cn.xq.domain.strategy.model.vo.RuleTreeNodeLineVO;
import cn.xq.domain.strategy.model.vo.RuleTreeNodeVO;
import cn.xq.domain.strategy.model.vo.RuleTreeVO;
import cn.xq.domain.strategy.service.rule.tree.ILogicTreeNode;
import cn.xq.domain.strategy.service.rule.tree.factory.DefaultTreeFactory;
import cn.xq.domain.strategy.service.rule.tree.factory.engine.IDecisionTreeEngine;
import lombok.extern.slf4j.Slf4j;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * @description: 决策树引擎实现
 */
@Slf4j
public class DecisionTreeEngine implements IDecisionTreeEngine {

    private final Map<String, ILogicTreeNode> logicTreeNodeGroup;

    private final RuleTreeVO ruleTreeVO;

    public DecisionTreeEngine(Map<String, ILogicTreeNode> logicTreeNodeGroup, RuleTreeVO ruleTreeVO) {
        this.logicTreeNodeGroup = logicTreeNodeGroup;
        this.ruleTreeVO = ruleTreeVO;
    }

    @Override
    public DefaultTreeFactory.StrategyAwardVO process(String userId, Long strategyId, Integer awardId, Date endDateTime) {
        DefaultTreeFactory.StrategyAwardVO strategyAwardData = null;

        // 获取基础信息
        String nextNode = ruleTreeVO.getTreeRootRuleNode();
        Map<String, RuleTreeNodeVO> treeNodeMap = ruleTreeVO.getTreeNodeMap();

        RuleTreeNodeVO ruleTreeNode = treeNodeMap.get(nextNode);
        while(null != nextNode){
            ILogicTreeNode logicTreeNode = logicTreeNodeGroup.get(ruleTreeNode.getRuleKey());
            String ruleValue = ruleTreeNode.getRuleValue();

            // 过滤后得到实体对象
            DefaultTreeFactory.TreeActionEntity logicEntity = logicTreeNode.logic(userId, strategyId, awardId, ruleValue, endDateTime);
            RuleLogicCheckTypeVO ruleLogicCheckType = logicEntity.getRuleLogicCheckType();
            strategyAwardData = logicEntity.getStrategyAwardVO();
            log.info("决策树引擎【{}】，treeId: {}，node:{}，code:{}", ruleTreeVO.getTreeName(), ruleTreeVO.getTreeId(), nextNode, ruleLogicCheckType);

            nextNode = nextNode(ruleLogicCheckType.getCode(), ruleTreeNode.getTreeNodeLineVOList());

            // 得到下一个节点
            ruleTreeNode = treeNodeMap.get(nextNode);
        }

        // 返回最终结果
        return strategyAwardData;
    }

    private String nextNode(String matterValue, List<RuleTreeNodeLineVO> ruleTreeNodeLineVOList){
        if(null == ruleTreeNodeLineVOList || ruleTreeNodeLineVOList.isEmpty())return null;
        for (RuleTreeNodeLineVO nodeLineVO : ruleTreeNodeLineVOList) {
            if(decisionLogic(matterValue, nodeLineVO)){
                return nodeLineVO.getRuleNodeTo();
            }
        }
//        throw new RuntimeException("决策树引擎，nextNode计算失败，未找到可执行节点！");
        return null;
    }


    public boolean decisionLogic(String matterValue, RuleTreeNodeLineVO nodeLineVO){
        switch (nodeLineVO.getRuleLimitType()){
            case EQUAL:
                return matterValue.equals(nodeLineVO.getRuleLimitValue().getCode());
                // 以下规则暂时不需要实现
            case GT:
            case LT:
            case GE:
            case LE:
            default:
                return false;
        }
    }
}
