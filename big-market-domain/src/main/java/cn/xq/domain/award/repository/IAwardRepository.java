package cn.xq.domain.award.repository;

import cn.xq.domain.award.model.aggregate.GiveOutPrizesAggregate;
import cn.xq.domain.award.model.aggregate.UserAwardRecordAggregate;

/**
 * @description: 奖品服务接口
 */
public interface IAwardRepository {

    void saveUserAwardRecord(UserAwardRecordAggregate userAwardRecordAggregate);

    String queryAwardConfig(Integer awardId);

    void saveGiveOutPrizesAggregate(GiveOutPrizesAggregate giveOutPrizesAggregate);

    String queryAwardKey(Integer awardId);
}
