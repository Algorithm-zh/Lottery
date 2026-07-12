package cn.xq.domain.award.repository;

import cn.xq.domain.award.model.aggregate.UserAwardRecordAggregate;

/**
 * @description: 奖品服务接口
 */
public interface IAwardRepository {

    void saveUserAwardRecord(UserAwardRecordAggregate userAwardRecordAggregate);
}
