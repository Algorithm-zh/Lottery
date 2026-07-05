package cn.xq.infrastructure.persistent.po;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * 抽奖活动参与次数表
 */
@Data
public class RaffleActivityCount {
    @Schema(description="自增ID")
    private Long id;
    @Schema(description="活动次数编号")
    private Long activityCountId;
    @Schema(description="总次数")
    private Integer totalCount;
    @Schema(description="日次数")
    private Integer dayCount;
    @Schema(description="月次数")
    private Integer monthCount;
    @Schema(description="创建时间")
    private Date createTime;
    @Schema(description="更新时间")
    private Date updateTime;
}
