package cn.xq.domain.strategy.model.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @description: 抽奖奖品实体,表示这是一个什么样的奖品
 */

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RaffleAwardEntity {

    @Schema(description="抽奖奖品ID-内部流转使用")
    private Integer awardId;
    @Schema(description="奖品标题（名称）")
    private String awardTitle;
    @Schema(description="奖品对接标识-每一个都是一个对应的发奖策略")
    private String awardConfig;
    @Schema(description="奖品顺序号")
    private Integer sort;
}
