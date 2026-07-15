package cn.xq.domain.strategy.service;

import cn.xq.domain.strategy.model.vo.RuleWeightVO;

import java.util.List;
import java.util.Map;

/**
 * @description: 抽奖规则接口
 */
public interface IRaffleRule {

    /**
     * 查询规则树ID集合查询奖品中加锁数量的配置【部分奖品需要抽奖N次解锁】
     * @param treeIds 规则树ID值
     * @return key 规则树， value rule_lock 加锁值
     */
    Map<String, Integer> queryAwardRuleLockCount(String[] treeIds);


    /**
     * 根据策略ID查询奖品规则权重
     * @param strategyId 策略ID
     * @return 奖品规则权重列表
     */
    List<RuleWeightVO> queryAwardRuleWeight(Long strategyId);

    /**
     * 根据活动ID查询奖品规则权重
     * @param activityId 活动ID
     * @return 奖品规则权重列表
     */
    List<RuleWeightVO> queryAwardRuleWeightByActivityId(Long activityId);
}
