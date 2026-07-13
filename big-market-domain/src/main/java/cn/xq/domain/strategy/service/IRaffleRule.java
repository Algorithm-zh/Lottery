package cn.xq.domain.strategy.service;

import java.util.Map;

/**
 * @description: 抽奖规则接口
 */
public interface IRaffleRule {

    Map<String, Integer> queryAwardRuleLockCount(String[] treeIds);
}
