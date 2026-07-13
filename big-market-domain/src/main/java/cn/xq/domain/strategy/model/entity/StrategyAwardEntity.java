package cn.xq.domain.strategy.model.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @description: 策略奖品实体
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StrategyAwardEntity {

    @Schema(description="抽奖策略ID")
    private Long strategyId;
    @Schema(description="抽奖奖品ID")
    private Integer awardId;
    @Schema(description="抽奖奖品标题")
    private String awardTitle;
    @Schema(description="抽奖奖品副标题")
    private String awardSubTitle;
    @Schema(description="奖品库存总量")
    private Integer awardCount;
    @Schema(description="奖品库存剩余")
    private Integer awardCountSurplus;
    @Schema(description="奖品中奖概率")
    private BigDecimal awardRate;
    @Schema(description = "奖品排序")
    private Integer sort;
    @Schema(description = "规则模型。 rule配置的模型同步到此，便于使用")
    private String ruleModels;
}
