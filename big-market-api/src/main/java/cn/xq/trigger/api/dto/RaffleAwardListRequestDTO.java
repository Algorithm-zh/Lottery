package cn.xq.trigger.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @description: 返回抽奖列表,请求对象
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RaffleAwardListRequestDTO {
    // 抽奖策略ID
    @Deprecated
    private Long strategyId;

    // 活动ID
    private Long activityId;

    // 用户ID
    private String userId;
}
