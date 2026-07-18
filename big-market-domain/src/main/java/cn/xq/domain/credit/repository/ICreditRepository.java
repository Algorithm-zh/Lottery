package cn.xq.domain.credit.repository;

import cn.xq.domain.credit.model.aggregate.TradeAggregate;
import cn.xq.domain.credit.model.entity.CreditAccountEntity;

/**
 * @description: TODO
 */
public interface ICreditRepository {
    void saveUserCreditTradeOrder(TradeAggregate tradeAggregate);

    CreditAccountEntity queryUserCreditAccount(String userId);
}
