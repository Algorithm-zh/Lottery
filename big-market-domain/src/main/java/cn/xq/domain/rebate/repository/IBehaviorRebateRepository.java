package cn.xq.domain.rebate.repository;

import cn.xq.domain.rebate.model.aggregate.BehaviorRebateAggregate;
import cn.xq.domain.rebate.model.entity.BehaviorRebateOrderEntity;
import cn.xq.domain.rebate.model.vo.BehaviorTypeVO;
import cn.xq.domain.rebate.model.vo.DailyBehaviorRebateVO;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @description: 行为返利服务仓储接口
 */
public interface IBehaviorRebateRepository {
    List<DailyBehaviorRebateVO> queryDailBehaviorRebateConfig(BehaviorTypeVO behaviorTypeVO);

    void saveUserRebateRecord(String userId, List<BehaviorRebateAggregate> behaviorRebateAggregates);

    List<BehaviorRebateOrderEntity> queryOrderByOutBusinessNo(String userId, String outBusinessNo);
}
