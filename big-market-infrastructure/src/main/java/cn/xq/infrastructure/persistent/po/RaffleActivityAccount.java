package cn.xq.infrastructure.persistent.po;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * 抽奖活动账户表
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RaffleActivityAccount {
    @Schema(description="自增ID")
    private Long id;
    @Schema(description="用户ID")
    private String userId;
    @Schema(description="活动ID")
    private Long activityId;
    @Schema(description="总次数")
    private Integer totalCount;
    @Schema(description="总次数-剩余")
    private Integer totalCountSurplus;
    @Schema(description="日次数")
    private Integer dayCount;
    @Schema(description="日次数-剩余")
    private Integer dayCountSurplus;
    @Schema(description="月次数")
    private Integer monthCount;
    @Schema(description="月次数-剩余")
    private Integer monthCountSurplus;
    @Schema(description="创建时间")
    private Date createTime;
    @Schema(description="更新时间")
    private Date updateTime;
}
