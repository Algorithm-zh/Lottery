package cn.xq.trigger.api.dto;

import lombok.Data;

/**
 * @description: 返回抽奖列表,请求对象
 */
@Data
public class RaffleAwardListRequestDTO {
    // 抽奖策略
    private Long strategyId;
}
