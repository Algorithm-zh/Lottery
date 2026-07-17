package cn.xq.domain.credit.repository;

import cn.xq.domain.credit.model.aggregate.TradeAggregate;

/**
 * @description: TODO
 */
public interface ICreditRepository {
    void saveUserCreditTradeOrder(TradeAggregate tradeAggregate);
}
