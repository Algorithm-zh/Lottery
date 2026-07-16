package cn.xq.domain.award.service;

import cn.xq.domain.award.model.entity.DistributeAwardEntity;
import cn.xq.domain.award.model.entity.UserAwardRecordEntity;

/**
 * @description: 奖品服务接口
 */
public interface IAwardService {

    void saveUserAwardRecord(UserAwardRecordEntity userAwardRecordEntity);

    void distributeAward(DistributeAwardEntity distributeAwardEntity);
}
