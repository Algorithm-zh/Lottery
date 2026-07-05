package cn.xq.infrastructure.persistent.po;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * 抽奖活动表
 */
@Data
public class RaffleActivity {
    @Schema(description="自增ID")
    private Long id;
    @Schema(description="活动ID")
    private Long activityId;
    @Schema(description="活动名称")
    private String activityName;
    @Schema(description="活动描述")
    private String activityDesc;
    @Schema(description="开始时间")
    private Date beginDateTime;
    @Schema(description="结束时间")
    private Date endDateTime;
    @Schema(description="库存总量")
    private Integer stockCount;
    @Schema(description="剩余库存")
    private Integer stockCountSurplus;
    @Schema(description="活动参与次数配置")
    private Long activityCountId;
    @Schema(description="抽奖策略ID")
    private Long strategyId;
    @Schema(description="活动状态")
    private String state;
    @Schema(description="创建时间")
    private Date createTime;
    @Schema(description="更新时间")
    private Date updateTime;
}
