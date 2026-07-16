package cn.xq.domain.strategy.service.rule.chain.impl;

import cn.xq.domain.strategy.repository.IStrategyRepository;
import cn.xq.domain.strategy.service.rule.chain.AbstractLogicChain;
import cn.xq.domain.strategy.service.rule.chain.factory.DefaultChainFactory;
import cn.xq.types.common.Constants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * @description: 黑名单方法
 */
@Slf4j
@Component("rule_blacklist")
public class BlackListLogicChain extends AbstractLogicChain {

    @Resource
    private IStrategyRepository repository;

    @Override
    public DefaultChainFactory.StrategyAwardVO logic(String userId, Long srategyId) {
        log.info("抽奖责任链-黑名单开始 userId: {} strategyId: {} ruleModel: {}", userId, srategyId, ruleModel());
        String ruleValue = repository.queryStrategyRuleValue(srategyId, ruleModel());
        String[] splitRuleValue = ruleValue.split(Constants.COLON);//100:user001,user002,user003
        //拆分得到奖品id
        Integer awardId = Integer.parseInt(splitRuleValue[0]);

        //获取黑名单比对当前用户是否是黑名单里的
        String[] userBlackIds = splitRuleValue[1].split(Constants.SPLIT);
        for (String userBlackId : userBlackIds) {
            if(userBlackId.equals(userId)){
                log.info("抽奖责任链-黑名单接管 userId: {} strategyId: {} ruleModel: {} awardId: {}", userId, srategyId, ruleModel(), awardId);
                return DefaultChainFactory.StrategyAwardVO.builder()
                        .awardId(awardId)
                        .logicModel(ruleModel())
                        // 写入默认配置黑名单奖品值，0.01~1,或者配置到数据库里
                        .awardRuleValue("0.01,1")
                        .build();
            }
        }
        // 继续过滤其它责任链
        log.info("抽奖责任链-黑名单放行 userId: {} strategyId: {} ruleModel: {}", userId, srategyId, ruleModel());
        return next().logic(userId, srategyId);
    }

    @Override
    protected String ruleModel() {
        return DefaultChainFactory.LogicModel.RULE_BLACKLIST.getCode();
    }
}
