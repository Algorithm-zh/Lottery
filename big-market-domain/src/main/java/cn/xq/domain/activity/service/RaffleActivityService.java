package cn.xq.domain.activity.service;

import cn.xq.domain.activity.repository.IActivityRepository;
import org.springframework.stereotype.Service;

/**
 * @description: 抽奖活动服务
 */
@Service
public class RaffleActivityService extends AbstractRaffleActivity{
    public RaffleActivityService(IActivityRepository activityRepository) {
        super(activityRepository);
    }
}
