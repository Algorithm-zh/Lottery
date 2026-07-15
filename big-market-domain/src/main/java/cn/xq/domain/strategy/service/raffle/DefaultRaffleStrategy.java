package cn.xq.domain.strategy.service.raffle;

import cn.xq.domain.strategy.model.entity.StrategyAwardEntity;
import cn.xq.domain.strategy.model.vo.RuleTreeVO;
import cn.xq.domain.strategy.model.vo.RuleWeightVO;
import cn.xq.domain.strategy.model.vo.StrategyAwardRuleModelVO;
import cn.xq.domain.strategy.model.vo.StrategyAwardStockKeyVO;
import cn.xq.domain.strategy.repository.IStrategyRepository;
import cn.xq.domain.strategy.service.AbstractRaffleStrategy;
import cn.xq.domain.strategy.service.IRaffleAward;
import cn.xq.domain.strategy.service.IRaffleRule;
import cn.xq.domain.strategy.service.IRaffleStock;
import cn.xq.domain.strategy.service.armory.IStrategyDispatch;
import cn.xq.domain.strategy.service.rule.chain.ILogicChain;
import cn.xq.domain.strategy.service.rule.chain.factory.DefaultChainFactory;
import cn.xq.domain.strategy.service.rule.tree.factory.DefaultTreeFactory;
import cn.xq.domain.strategy.service.rule.tree.factory.engine.IDecisionTreeEngine;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;


/**
 * @description: TODO
 */
@Slf4j
@Service
public class DefaultRaffleStrategy extends AbstractRaffleStrategy implements IRaffleAward, IRaffleStock, IRaffleRule {

    public DefaultRaffleStrategy(DefaultTreeFactory defaultTreeFactory, DefaultChainFactory defaultChainFactory, IStrategyDispatch strategyDispatch, IStrategyRepository repository) {
        super(defaultTreeFactory, defaultChainFactory, strategyDispatch, repository);
    }

    @Override
    public DefaultChainFactory.StrategyAwardVO raffleLogicChain(String userId, Long strategyId) {
        ILogicChain logicChain = defaultChainFactory.openLogicChain(strategyId);
        return logicChain.logic(userId, strategyId);
    }

    @Override
    public DefaultTreeFactory.StrategyAwardVO raffleLogicTree(String userId, Long strategyId, Integer awardId) {
        return raffleLogicTree(userId, strategyId, awardId, null);
    }

    @Override
    public DefaultTreeFactory.StrategyAwardVO raffleLogicTree(String userId, Long strategyId, Integer awardId, Date endDateTime) {
        StrategyAwardRuleModelVO strategyAwardRuleModelVO = repository.queryStrategyAwardRuleModel(strategyId, awardId);
        if(null == strategyAwardRuleModelVO){
            // 没配规则，直接返回奖品
            return DefaultTreeFactory.StrategyAwardVO.builder()
                    .awardId(awardId).build();
        }
        // 查规则树
        RuleTreeVO ruleTreeVO = repository.queryRuleTreeVOByTreeId(strategyAwardRuleModelVO.getRuleModels());
        if(null == ruleTreeVO){
            throw new RuntimeException("存在抽奖策略配置的规则模型 key，未在库表rule_tree、rule_tree_node、rule_tree_line 配置对应规则树信息");
        }
        IDecisionTreeEngine treeEngine = defaultTreeFactory.openLogiceTree(ruleTreeVO);
        return treeEngine.process(userId, strategyId, awardId, endDateTime);
    }

    @Override
    public StrategyAwardStockKeyVO takeQueueValue() throws InterruptedException {
        return repository.takeQueueValue();
    }

    @Override
    public void updateStrategyAwardStock(Long strategyId, Integer awardId) {
        //更新数据库
        repository.updateStrategyAwardStock(strategyId, awardId);
    }

    @Override
    public List<StrategyAwardEntity> queryRaffleStrategyAwardList(Long strategyId) {
        return repository.queryStrategyAwardList(strategyId);
    }

    @Override
    public List<StrategyAwardEntity> queryRaffleStrategyAwardListByActivityId(Long activityId) {
        Long strategyId = repository.queryStrategyIdByActivityId(activityId);
        return queryRaffleStrategyAwardList(strategyId);
    }

    @Override
    public Map<String, Integer> queryAwardRuleLockCount(String[] treeIds) {
        return repository.queryAwardRuleLockCount(treeIds);
    }

    @Override
    public List<RuleWeightVO> queryAwardRuleWeight(Long strategyId) {
        return repository.queryAwardRuleWeight(strategyId);
    }

    @Override
    public List<RuleWeightVO> queryAwardRuleWeightByActivityId(Long activityId) {
        Long strategyId = repository.queryStrategyIdByActivityId(activityId);
        return queryAwardRuleWeight(strategyId);
    }
}
