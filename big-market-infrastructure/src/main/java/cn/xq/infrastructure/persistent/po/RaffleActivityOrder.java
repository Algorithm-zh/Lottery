package cn.xq.infrastructure.persistent.po;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 抽奖活动单
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RaffleActivityOrder {
    @Schema(description="自增ID")
    private Long id;
    @Schema(description="用户ID")
    private String userId;
    @Schema(description="商品sku")
    private Long sku;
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
    @Schema(description="总次数")
    private Integer totalCount;
    @Schema(description="日次数")
    private Integer dayCount;
    @Schema(description="月次数")
    private Integer monthCount;
    @Schema(description = "支付金额【积分】")
    private BigDecimal payAmount;
    @Schema(description="订单状态（complete）")
    private String state;
    @Schema(description="业务仿重ID - 外部透传的，确保幂等")
    private String outBusinessNo;
    @Schema(description="创建时间")
    private Date createTime;
    @Schema(description="更新时间")
    private Date updateTime;
}
