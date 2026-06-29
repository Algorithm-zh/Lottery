package cn.xq.domain.strategy.service.rule.chain.factory;

import cn.xq.domain.strategy.model.entity.StrategyEntity;
import cn.xq.domain.strategy.repository.IStrategyRepository;
import cn.xq.domain.strategy.service.rule.chain.ILogicChain;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * @description: 默认责任链工厂
 */
@Service
public class DefaultChainFactory {

    private final Map<String , ILogicChain> logicChainGroup;

    private final IStrategyRepository repository;

    public DefaultChainFactory(Map<String, ILogicChain> logicChainGroup, IStrategyRepository strategyRepository) {
        this.logicChainGroup = logicChainGroup;
        this.repository = strategyRepository;
    }

    public ILogicChain openLogicChain(Long strategyId){
        StrategyEntity strategy = repository.queryStrategyEntityByStrategyId(strategyId);
        String[] ruleModels = strategy.ruleModels();

        if(null == ruleModels || 0 == ruleModels.length){
            return logicChainGroup.get("default");
        }

        ILogicChain logicChain = logicChainGroup.get(ruleModels[0]);
        ILogicChain current = logicChain;
        for(int i = 1; i < ruleModels.length; i ++){
            ILogicChain nextChain = logicChainGroup.get(ruleModels[i]);
            current.appendNext(nextChain);
            current = current.next();
        }
        current.appendNext(logicChainGroup.get("default"));

        return logicChain;
    }
}
