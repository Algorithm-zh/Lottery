package cn.xq.domain.strategy.service;

import cn.xq.domain.strategy.model.vo.StrategyAwardStockKeyVO;

/**
 * @description: 抽奖库存相关，获取库存消耗队列
 */
public interface IRaffleStock {

    /**
     * @description: 获取奖品库存消耗队列
     * @return:  奖品库存key信息
     */
    StrategyAwardStockKeyVO takeQueueValue() throws InterruptedException;


    /**
     * @description: 更新奖品库存消耗记录
     * @param: strategyId
     * @param awardId
     */
    void updateStrategyAwardStock(Long strategyId, Integer awardId);
}
