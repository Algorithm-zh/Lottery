package cn.xq.domain.strategy.model.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @description: 规则物料实体对象，用于过滤规则的必要参数信息
 */
@Data
public class RuleMatterEntity {

    @Schema(description="用户ID")
    private String userId;
    @Schema(description="抽奖策略ID")
    private Long strategyId;
    @Schema(description="抽奖奖品ID-内部流转使用[规则类型为策略，则不需要奖品]")
    private Integer awardId;
    @Schema(description="抽奖规则类型[rule_random-随机值计算、rule_lock-抽奖几次后解锁、rule_luck_award-幸运奖（兜底）]")
    private String ruleModel;
}
