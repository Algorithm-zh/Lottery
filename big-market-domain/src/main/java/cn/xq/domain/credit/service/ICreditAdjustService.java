package cn.xq.domain.credit.service;

import cn.xq.domain.credit.model.entity.TradeEntity;

/**
 * @description: 积分调额服务
 */
public interface ICreditAdjustService {

    String createOrder(TradeEntity tradeEntity);
}
