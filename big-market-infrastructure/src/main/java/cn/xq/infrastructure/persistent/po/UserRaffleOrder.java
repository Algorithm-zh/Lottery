package cn.xq.infrastructure.persistent.po;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * 用户抽奖订单表
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserRaffleOrder {
    @Schema(description="")
    private Integer id;
    @Schema(description="用户ID")
    private String userId;
    @Schema(description="活动ID")
    private Long activityId;
    @Schema(description="活动名称")
    private String activityName;
    @Schema(description="抽奖策略ID")
    private Long strategyId;
    @Schema(description="订单ID")
    private String orderId;
    @Schema(description="下单时间")
    private Date orderTime;
    @Schema(description="订单状态；create-创建、used-已使用、cancel-已作废")
    private String orderState;
    @Schema(description="创建时间")
    private Date createTime;
    @Schema(description="更新时间")
    private Date updateTime;
}
