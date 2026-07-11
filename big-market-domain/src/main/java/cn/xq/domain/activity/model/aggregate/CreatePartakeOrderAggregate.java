package cn.xq.domain.activity.model.aggregate;

import cn.xq.domain.activity.model.entity.ActivityAccountDayEntity;
import cn.xq.domain.activity.model.entity.ActivityAccountEntity;
import cn.xq.domain.activity.model.entity.ActivityAccountMonthEntity;
import cn.xq.domain.activity.model.entity.UserRaffleOrderEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @description: 参与活动订单聚合对象
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreatePartakeOrderAggregate {

    private String userId;

    private Long activityId;

    private ActivityAccountEntity activityAccountEntity;

    private boolean isExistAccountDay = true;

    private ActivityAccountDayEntity activityAccountDayEntity;

    private boolean isExistAccountMonth = true;

    private ActivityAccountMonthEntity activityAccountMonthEntity;

    private UserRaffleOrderEntity userRaffleOrderEntity;

}
