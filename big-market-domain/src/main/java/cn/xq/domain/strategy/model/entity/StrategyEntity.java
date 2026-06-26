package cn.xq.domain.strategy.model.entity;

import cn.xq.types.common.Constants;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.StringUtils;

/**
 * @description: 策略实体
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StrategyEntity {

    @Schema(description="抽奖策略ID")
    private Integer strategyId;
    @Schema(description="抽奖策略描述")
    private String strategyDesc;
    @Schema(description="策略模型")
    private String ruleModels;

    //实体可以写本身的一些逻辑，这是区别于po对象的地方

    public String[] ruleModels(){
        if(StringUtils.isBlank(ruleModels))return null;
        return ruleModels.split(Constants.SPLIT);
    }

    public String getRuleWeight(){
        if(this.ruleModels != null && !this.ruleModels.isEmpty()){
            String[] ruleModels = this.ruleModels();
            for (String ruleModel : ruleModels) {
                if("rule_weight".equals(ruleModel))return ruleModel;
            }
        }
        return null;
    }
}
