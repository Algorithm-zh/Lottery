package cn.xq.domain.award.service.distribute;

import cn.xq.domain.award.model.entity.DistributeAwardEntity;

/**
 * @description: 分发奖品接口
 */
public interface IDistributeAward {

    void giveOutPrizes(DistributeAwardEntity distributeAwardEntity);
}
