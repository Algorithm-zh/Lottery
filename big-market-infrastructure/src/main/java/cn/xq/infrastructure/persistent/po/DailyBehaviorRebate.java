package cn.xq.infrastructure.persistent.po;


import java.util.Date;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 日常行为返利活动配置
 */
@Data
public class DailyBehaviorRebate {
    @Schema(description="自增ID")
    private Integer id;
    @Schema(description="行为类型（sign 签到、openai_pay 支付）")
    private String behaviorType;
    @Schema(description="返利描述")
    private String rebateDesc;
    @Schema(description="返利类型（sku 活动库存充值商品、integral 用户活动积分）")
    private String rebateType;
    @Schema(description="返利配置")
    private String rebateConfig;
    @Schema(description="状态（open 开启、close 关闭）")
    private String state;
    @Schema(description="创建时间")
    private Date createTime;
    @Schema(description="更新时间")
    private Date updateTime;
}
