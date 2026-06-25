package cn.xq.domain.strategy.service;

import cn.xq.domain.strategy.model.entity.RaffleAwardEntity;
import cn.xq.domain.strategy.model.entity.RaffleFactorEntity;

/**
 * @description: 抽奖策略接口
 */
public interface IRaffleStrategy {

    /**
     * 执行抽奖
     *
     * @param raffleFactorEntity 抽奖因子
     */
    RaffleAwardEntity performRaffle(RaffleFactorEntity raffleFactorEntity);
}
