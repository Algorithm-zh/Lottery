package cn.xq.domain.activity.service.quota.policy.impl;

import cn.xq.domain.activity.model.aggregate.CreateQuotaOrderAggregate;
import cn.xq.domain.activity.model.vo.OrderStateVO;
import cn.xq.domain.activity.repository.IActivityRepository;
import cn.xq.domain.activity.service.quota.policy.ITradePolicy;
import org.springframework.stereotype.Component;

/**
 * @description: 积分类需要支付类型
 */
@Component("credit_pay_trade")
public class CreditPayTradePolicy implements ITradePolicy {

    private final IActivityRepository activityRepository;

    public CreditPayTradePolicy(IActivityRepository activityRepository) {
        this.activityRepository = activityRepository;
    }

    @Override
    public void trade(CreateQuotaOrderAggregate createQuotaOrderAggregate) {
        createQuotaOrderAggregate.setOrderState(OrderStateVO.wait_pay);
        activityRepository.doSaveCreditPayOrder(createQuotaOrderAggregate);
    }
}
