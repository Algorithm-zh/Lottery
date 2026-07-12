package cn.xq.infrastructure.persistent.po;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * 用户中奖记录表
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserAwardRecord {
    @Schema(description="自增ID")
    private Integer id;
    @Schema(description="用户ID")
    private String userId;
    @Schema(description="活动ID")
    private Long activityId;
    @Schema(description="抽奖策略ID")
    private Long strategyId;
    @Schema(description="抽奖订单ID【作为幂等使用】")
    private String orderId;
    @Schema(description="奖品ID")
    private Integer awardId;
    @Schema(description="奖品标题（名称）")
    private String awardTitle;
    @Schema(description="中奖时间")
    private Date awardTime;
    @Schema(description="奖品状态；create-创建、completed-发奖完成")
    private String awardState;
    @Schema(description="创建时间")
    private Date createTime;
    @Schema(description="更新时间")
    private Date updateTime;
}
