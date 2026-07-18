package cn.xq.domain.credit.service;

import cn.xq.domain.credit.model.entity.TradeEntity;

/**
 * @description: 积分调额服务
 */
public interface ICreditAdjustService {

    /**
     * 创建增加积分额度订单
     * @param tradeEntity 交易实体对象
     * @return 单号
     */
    String createOrder(TradeEntity tradeEntity);
}
