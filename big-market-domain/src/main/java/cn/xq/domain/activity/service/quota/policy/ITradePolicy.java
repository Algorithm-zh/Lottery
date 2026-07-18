package cn.xq.domain.activity.service.quota.policy;

import cn.xq.domain.activity.model.aggregate.CreateQuotaOrderAggregate;

/**
 * @description: TODO
 */
public interface ITradePolicy {

    void trade(CreateQuotaOrderAggregate createQuotaOrderAggregate);
}
