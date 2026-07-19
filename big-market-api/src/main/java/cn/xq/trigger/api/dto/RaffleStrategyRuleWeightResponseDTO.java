package cn.xq.trigger.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * @description: TODO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RaffleStrategyRuleWeightResponseDTO implements Serializable {

    private Integer ruleWeightCount;

    private Integer userActivityAccountTotalUseCount;

    private List<StrategyAward> strategyAwards;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class StrategyAward{

        private Integer awardId;

        private String awardTitle;

    }
}
