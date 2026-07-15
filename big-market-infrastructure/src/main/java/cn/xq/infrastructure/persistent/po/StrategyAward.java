package cn.xq.infrastructure.persistent.po;


import java.math.BigDecimal;
import java.util.Date;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.checkerframework.common.value.qual.ArrayLen;

/**
 * 抽奖策略奖品明细配置-概率，规则
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StrategyAward {
    @Schema(description="自增ID")
    private Long id;
    @Schema(description="抽奖策略ID")
    private Long strategyId;
    @Schema(description="抽奖奖品ID")
    private Integer awardId;
    @Schema(description="抽奖奖品标题")
    private String awardTitle;
    @Schema(description="抽奖奖品副标题")
    private String awardSubtitle;
    @Schema(description="奖品库存总量")
    private Integer awardCount;
    @Schema(description="奖品库存剩余")
    private Integer awardCountSurplus;
    @Schema(description="奖品中奖概率")
    private BigDecimal awardRate;
    @Schema(description="规则模型，rule配置规则记录")
    private String ruleModels;
    @Schema(description="排序")
    private Integer sort;
    @Schema(description="创建时间")
    private Date createTime;
    @Schema(description="更新时间")
    private Date updateTime;
}
