package cn.xq.domain.activity.service.quota;

import cn.xq.domain.activity.model.entity.ActivityCountEntity;
import cn.xq.domain.activity.model.entity.ActivityEntity;
import cn.xq.domain.activity.model.entity.ActivitySkuEntity;
import cn.xq.domain.activity.repository.IActivityRepository;
import cn.xq.domain.activity.service.quota.rule.factory.DefaultActivityChainFactory;

/**
 * @description: 抽奖活动支撑类
 * 做一些查询操作等,供抽奖来实验
 */
public class RaffleActivityAccountQuotaSupport {

    protected IActivityRepository activityRepository;

    protected DefaultActivityChainFactory defaultActivityChainFactory;

    public RaffleActivityAccountQuotaSupport(IActivityRepository activityRepository, DefaultActivityChainFactory defaultActivityChainFactory) {
        this.activityRepository = activityRepository;
        this.defaultActivityChainFactory = defaultActivityChainFactory;
    }

    public ActivitySkuEntity queryActivitySku(Long sku){
        return activityRepository.queryActivitySku(sku);
    }

    public ActivityEntity queryRaffleActivityByActivityId(Long activityId){
        return activityRepository.queryRaffleActivityByActivityId(activityId);
    }

    public ActivityCountEntity queryRaffleActivityCountByActivityCountId(Long activityCountId){
        return activityRepository.queryRaffleActivityCountByActivityCountId(activityCountId);
    }
}
