package cn.xq.domain.strategy.service.rule.chain.impl;

import cn.xq.domain.strategy.model.entity.RuleActionEntity;
import cn.xq.domain.strategy.model.vo.RuleLogicCheckTypeVO;
import cn.xq.domain.strategy.repository.IStrategyRepository;
import cn.xq.domain.strategy.service.armory.IStrategyDispatch;
import cn.xq.domain.strategy.service.rule.chain.AbstractLogicChain;
import cn.xq.domain.strategy.service.rule.chain.factory.DefaultChainFactory;
import cn.xq.types.common.Constants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @description: 权重
 */
@Slf4j
@Component("rule_weight") //加名字(bean的名称)，和数据库里的名称对应上
public class RuleWeightLogicChain extends AbstractLogicChain {

    @Resource
    private IStrategyRepository repository;

    @Resource
    private IStrategyDispatch strategyDispatch;

    public Long userScore = 0L;


    /**
     * 权重逻辑过滤
     * 1. 权重规则格式:4000:102,103,104,105 5000:102,103,104,105,106,107 6000:102,103,104,105,106,107,108,109
     * 2. 解析数据格式，判断哪个范围符合用户的特定抽奖范围
     */
    @Override
    public DefaultChainFactory.StrategyAwardVO logic(String userId, Long strategyId) {
        log.info("抽奖责任链-权重开始 userId:{} strategyId:{} ruleModel:{}", userId, strategyId, ruleModel());

        String ruleValue = repository.queryStrategyRuleValue(strategyId, ruleModel());

        // 1.根据用户ID查询用户抽奖消耗的积分制，本版本先写死，后续从数据库里查
        Map<Long, String> analyticalValueGroup = getAnalyticalValue(ruleValue);
        if(null == analyticalValueGroup || analyticalValueGroup.isEmpty()){
            return null;
        }

        // 2.转换keys值，并默认排序
        List<Long> analyticalSortedKeys = new ArrayList<>(analyticalValueGroup.keySet());
        Collections.sort(analyticalSortedKeys);

        // 查询用户的抽奖次数
        Integer userScore = repository.queryActivityAccountTotalUseCount(userId, strategyId);

        // 3.找出最小符合的值，比如[4500积分，能找到4000:102,103,104,105], [5500积分，能找到5000:102,103,104,105,106,107], [6000积分，能找到6000:102,103,104,105,106,107,108,109]
        Long nextValue = analyticalSortedKeys.stream()
                .filter(key -> userScore >= key)
                .findFirst()
                .orElse(null);

        if(null != nextValue){
            Integer awardId = strategyDispatch.getRandomAwardId(strategyId, analyticalValueGroup.get(nextValue));
            log.info("抽奖责任链-权重接管 userId: {} strategyId: {} ruleModel: {} awardId: {}", userId, strategyId, ruleModel(), awardId);
            return DefaultChainFactory.StrategyAwardVO.builder()
                    .awardId(awardId)
                    .logicModel(ruleModel())
                    .build();
        }

        // 4.过滤其它责任链
        log.info("抽奖责任链-权重放行 userId: {} strategyId: {} ruleModel: {}", userId, strategyId, ruleModel());
        return next().logic(userId, strategyId);
    }

    @Override
    protected String ruleModel() {
        return DefaultChainFactory.LogicModel.RULE_WEIGHT.getCode();
    }

    private Map<Long, String> getAnalyticalValue(String ruleValue){
        String[] ruleValueGroups = ruleValue.split(Constants.SPACE);
        Map<Long, String> ruleValueMap = new HashMap<>();
        for (String ruleValueKey : ruleValueGroups) {
            if (ruleValueKey == null || ruleValueKey.isEmpty()) {
                return ruleValueMap;
            }
            // 分割字符串获取键值
            String[] parts = ruleValueKey.split(Constants.COLON);
            if(parts.length != 2){
                throw new IllegalArgumentException("规则值格式错误" + ruleValueKey);
            }
            ruleValueMap.put(Long.valueOf(parts[0]), ruleValueKey);
        }
        return ruleValueMap;
    }
}
