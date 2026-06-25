package cn.xq.domain.strategy.model.entity;

import cn.xq.types.common.Constants;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @description: 策略规则实体
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StrategyRuleEntity {

    @Schema(description="抽奖策略ID")
    private Long strategyId;
    @Schema(description="抽奖奖品ID")
    private Integer awardId;
    @Schema(description="抽奖规则类型[1-策略规则、2-奖品规则]")
    private Integer ruleType;
    @Schema(description="抽奖规则类型[rule_lock]")
    private String ruleModel;
    @Schema(description="抽奖规则比值")
    private String ruleValue;
    @Schema(description="抽奖规则描述")
    private String ruleDesc;

    /**
     * 获取权重值
     * 数据案例: 4000:102,103,104,105 5000:102,103,104,105,106,107 6000:102,103,104,105,106,107,108,109
     */
    public Map<String, List<Integer>> getRuleWeightValues(){
        if(!"rule_weight".equals(ruleModel))return null;
        String[] ruleValueGroups = ruleValue.split(Constants.SPACE);
        Map<String, List<Integer>> resultMap = new HashMap<>();
        for (String ruleValueGroup : ruleValueGroups) {
            // 检查输入是否为空
            if(ruleValueGroup == null || ruleValueGroup.isEmpty()){
                return resultMap;
            }
            //分割字符串获取键值
            String[] parts = ruleValueGroup.split(Constants.COLON);//积分值:奖品ID
            if(parts.length != 2){
                throw new IllegalArgumentException("rule_weight rule invalid input format" + ruleValueGroup);
            }
            //解析出奖品ID
            String[] valueStrings = parts[1].split(Constants.SPLIT);
            List<Integer> values = new ArrayList<>();
            for (String valueString : valueStrings) {
                values.add(Integer.parseInt(valueString));
            }
            resultMap.put(ruleValueGroup, values);//key值就是类似4000:102,103,104,105这种值, value就是奖品ID
        }
        return resultMap;
    }
}
