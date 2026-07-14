package cn.xq.domain.rebate.model.aggregate;

import cn.xq.domain.rebate.model.entity.BehaviorRebateOrderEntity;
import cn.xq.domain.rebate.model.entity.TaskEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @description: 行为返利聚合对象
 */
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BehaviorRebateAggregate {

    private String userId;

    private BehaviorRebateOrderEntity behaviorRebateOrderEntity;

    private TaskEntity taskEntity;

}
