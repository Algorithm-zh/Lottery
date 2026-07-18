package cn.xq.infrastructure.persistent.po;


import java.math.BigDecimal;
import java.util.Date;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 抽奖活动sku表
 */
@Data
public class RaffleActivitySku {
    @Schema(description="自增ID")
    private Integer id;
    @Schema(description="商品sku - 把每一个组合当做一个商品")
    private Long sku;
    @Schema(description="活动ID")
    private Long activityId;
    @Schema(description="活动个人参与次数ID")
    private Long activityCountId;
    @Schema(description="商品库存")
    private Integer stockCount;
    @Schema(description="剩余库存")
    private Integer stockCountSurplus;
    @Schema(description = "商品金额【积分】")
    private BigDecimal productAmount;
    @Schema(description="创建时间")
    private Date createTime;
    @Schema(description="更新时间")
    private Date updateTime;
}
