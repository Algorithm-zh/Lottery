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
    private Integer strategyId;
    @Schema(description="抽奖奖品ID")
    private Integer awardId;
    @Schema(description="奖品库存总量")
    private Integer awardCount;
    @Schema(description="奖品库存剩余")
    private Integer awardCountSurplus;
    @Schema(description="奖品中奖概率")
    private BigDecimal awardRate;
}
