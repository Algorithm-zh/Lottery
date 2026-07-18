package cn.xq.domain.activity.service.quota.policy.impl;

import cn.xq.domain.activity.model.aggregate.CreateQuotaOrderAggregate;
import cn.xq.domain.activity.model.vo.OrderStateVO;
import cn.xq.domain.activity.repository.IActivityRepository;
import cn.xq.domain.activity.service.quota.policy.ITradePolicy;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * @description: 返利不需要支付类型
 */
@Component("rebate_no_pay_trade")
public class RebateNoPayTradePolicy implements ITradePolicy {

    private final IActivityRepository activityRepository;

    public RebateNoPayTradePolicy(IActivityRepository activityRepository) {
        this.activityRepository = activityRepository;
    }

    @Override
    public void trade(CreateQuotaOrderAggregate createQuotaOrderAggregate) {
        createQuotaOrderAggregate.setOrderState(OrderStateVO.completed);
        createQuotaOrderAggregate.getActivityOrderEntity().setPayAmount(BigDecimal.ZERO);
        activityRepository.doSaveNoPayOrder(createQuotaOrderAggregate);
    }
}
