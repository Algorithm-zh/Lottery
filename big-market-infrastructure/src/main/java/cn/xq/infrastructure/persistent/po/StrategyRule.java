package cn.xq.infrastructure.persistent.po;


import java.util.Date;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 抽奖策略规则
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StrategyRule {
    @Schema(description="id")
    private Long id;
    @Schema(description="抽奖策略ID")
    private Long strategyId;
    @Schema(description="抽奖奖品ID")
    private Integer awardId;
    @Schema(description="抽奖规则类型[1-策略规则、2-奖品规则]")
    private Integer ruleType;
    @Schema(description="抽奖规则类型[rule_random-随机值计算、rule_lock-抽奖几次后解锁、rule_luck_award-幸运奖（兜底）]")
    private String ruleModel;
    @Schema(description="抽奖规则比值")
    private String ruleValue;
    @Schema(description="抽奖规则描述")
    private String ruleDesc;
    @Schema(description="创建时间")
    private Date createTime;
    @Schema(description="修改时间")
    private Date updateTime;
}
