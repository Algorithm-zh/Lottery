package cn.xq.domain.strategy.model.entity;

import cn.xq.domain.strategy.model.vo.RuleLogicCheckTypeVO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @description: 规则动作实体，这里泛型的作用是规范化，你传的类型必须是继承了这个类的类，我提供了几个类你就传哪几个类
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RuleActionEntity <T extends RuleActionEntity.RaffleEntity>{


    private String code = RuleLogicCheckTypeVO.ALLOW.getCode();

    private String info = RuleLogicCheckTypeVO.ALLOW.getInfo();

    private String ruleModel;

    private T data;

    // 主要是做个规范，表示你只能传这个规范下的实体
    static public class RaffleEntity{

    }


    @EqualsAndHashCode(callSuper = true)
    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    // 抽奖之前
    static public class RaffleBeforeEntity extends RaffleEntity{
        /** 抽奖策略ID */
        private Long strategyId;

        /** 权重key；用于抽奖时可以选择权重抽奖 */
        private String ruleWeightValueKey;

        /** 奖品ID */
        private Integer awardId;//如果你在黑名单，我直接给你返回奖品，不用抽了
    }

    // 抽奖之中
    static public class RaffleCenterEntity extends RaffleEntity{

    }

    // 抽奖之后
    static public class RaffleAfterEntity extends RaffleEntity{

    }
}
