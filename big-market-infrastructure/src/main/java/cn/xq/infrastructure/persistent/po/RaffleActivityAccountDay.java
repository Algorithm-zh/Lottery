package cn.xq.infrastructure.persistent.po;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 抽奖活动账户表 日次数表
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RaffleActivityAccountDay {

    private final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

    @Schema(description="自增ID")
    private Integer id;
    @Schema(description="用户ID")
    private String userId;
    @Schema(description="活动ID")
    private Long activityId;
    @Schema(description="日期（yyyy-mm-dd）")
    private String day;
    @Schema(description="日次数")
    private Integer dayCount;
    @Schema(description="日次数-剩余")
    private Integer dayCountSurplus;
    @Schema(description="创建时间")
    private Date createTime;
    @Schema(description="更新时间")
    private Date updateTime;


    public String currentDay(){
        return dateFormat.format(new Date());
    }
}
