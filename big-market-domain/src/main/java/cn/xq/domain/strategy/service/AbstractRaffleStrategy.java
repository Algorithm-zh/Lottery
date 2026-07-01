package cn.xq.domain.strategy.service;

import cn.xq.domain.strategy.model.entity.RaffleAwardEntity;
import cn.xq.domain.strategy.model.entity.RaffleFactorEntity;
import cn.xq.domain.strategy.repository.IStrategyRepository;
import cn.xq.domain.strategy.service.armory.IStrategyDispatch;
import cn.xq.domain.strategy.service.rule.chain.factory.DefaultChainFactory;
import cn.xq.domain.strategy.service.rule.tree.factory.DefaultTreeFactory;
import cn.xq.types.enums.ResponseCode;
import cn.xq.types.exception.AppException;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

/**
 * @description: 抽奖策略抽象类, 把一些通用的东西可以写到这里
 */
@Slf4j
public abstract class AbstractRaffleStrategy implements IRaffleStrategy, IRaffleStock {

    // 策略仓储服务 -》 domain层像一个大厨，仓储层提供米面粮油
    protected IStrategyRepository repository;

    // 策略调度服务 -》 只负责抽奖处理，通过新增接口的方式，隔离职责，不需要使用方关心或者调用抽奖的初始化
    protected IStrategyDispatch strategyDispatch;

    protected final DefaultChainFactory defaultChainFactory;

    protected final DefaultTreeFactory defaultTreeFactory;

    public AbstractRaffleStrategy(DefaultTreeFactory defaultTreeFactory, DefaultChainFactory defaultChainFactory, IStrategyDispatch strategyDispatch, IStrategyRepository repository) {
        this.defaultTreeFactory = defaultTreeFactory;
        this.defaultChainFactory = defaultChainFactory;
        this.strategyDispatch = strategyDispatch;
        this.repository = repository;
    }

    @Override
    public RaffleAwardEntity performRaffle(RaffleFactorEntity raffleFactorEntity) {
        // 1.参数校验
        String userId = raffleFactorEntity.getUserId();
        Long strategyId = raffleFactorEntity.getStrategyId();
        if(null == strategyId || StringUtils.isBlank(userId)){
            throw new AppException(ResponseCode.ILLEGAL_PARAMETER.getCode(), ResponseCode.ILLEGAL_PARAMETER.getInfo());
        }

        // 2.责任链抽奖计算【这步拿到的是初步的抽奖ID，之后需要根据ID处理抽奖】 注意；黑名单、权重等非默认抽奖的ijie返回抽奖结果
        DefaultChainFactory.StrategyAwardVO chainStrategyAwardVO = raffleLogicChain(userId, strategyId);
        log.info("抽奖策略计算-责任链 userId: {} strategyId: {} ruleModel: {} awardId: {}", userId, strategyId, chainStrategyAwardVO.getLogicModel(), chainStrategyAwardVO.getAwardId());
        if(!DefaultChainFactory.LogicModel.RULE_DEFAULT.getCode().equals(chainStrategyAwardVO.getLogicModel())){
            return RaffleAwardEntity.builder()
                    .awardId(chainStrategyAwardVO.getAwardId())
                    .build();
        }

        // 3.规则树抽奖过滤【奖品ID，会根据抽奖次数判断、库存判断、兜底返回最终的可获得奖品信息】
        DefaultTreeFactory.StrategyAwardVO treeStrategyAwardVO = raffleLogicTree(userId, strategyId, chainStrategyAwardVO.getAwardId());
        log.info("抽奖策略计算-规则树 userId: {} strategyId: {} awardId: {} awardValue :{}", userId, strategyId, treeStrategyAwardVO.getAwardId(), treeStrategyAwardVO.getAwardRuleValue());


        return RaffleAwardEntity.builder()
                .awardId(treeStrategyAwardVO.getAwardId())
                .awardConfig(treeStrategyAwardVO.getAwardRuleValue())
                .build();
    }


    /**
     * 抽奖计算， 责任链抽象方法
     * @param userId
     * @param strategyId
     * @return 奖品ID
     */
    public abstract DefaultChainFactory.StrategyAwardVO raffleLogicChain(String userId, Long strategyId);

    /**
     * 抽奖结果过滤， 决策树抽象方法
     * @param userId
     * @param strategyId
     * @param awardId
     * @return 奖品ID
     */
    public abstract DefaultTreeFactory.StrategyAwardVO raffleLogicTree(String userId, Long strategyId, Integer awardId);

}
