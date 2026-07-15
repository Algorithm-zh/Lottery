package cn.xq.infrastructure.persistent.po;


import java.util.Date;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 用户行为返利流水订单表
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserBehaviorRebateOrder {
    @Schema(description="自增ID")
    private Integer id;
    @Schema(description="用户ID")
    private String userId;
    @Schema(description="订单ID")
    private String orderId;
    @Schema(description="行为类型（sign 签到、openai_pay 支付）")
    private String behaviorType;
    @Schema(description="返利描述")
    private String rebateDesc;
    @Schema(description="返利类型（sku 活动库存充值商品、integral 用户活动积分）")
    private String rebateType;
    @Schema(description="返利配置【sku值，积分值】")
    private String rebateConfig;
    @Schema(description="业务防重ID - 外部透传，方便查询使用")
    private String outBusinessNo;
    @Schema(description="业务ID - 拼接的唯一值")
    private String bizId;
    @Schema(description="创建时间")
    private Date createTime;
    @Schema(description="更新时间")
    private Date updateTime;
}
