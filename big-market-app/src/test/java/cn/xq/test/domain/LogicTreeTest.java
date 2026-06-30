package cn.xq.test.domain;
import java.util.HashMap;
import java.util.Objects;

import cn.xq.domain.strategy.model.vo.RuleLimitTypeVO;
import cn.xq.domain.strategy.model.vo.RuleTreeVO;
import cn.xq.domain.strategy.service.rule.tree.factory.engine.IDecisionTreeEngine;
import com.alibaba.fastjson.JSON;
import com.google.common.collect.Lists;
import static org.junit.Assert.assertEquals;

import cn.xq.domain.strategy.model.vo.RuleLogicCheckTypeVO;
import cn.xq.domain.strategy.model.vo.RuleTreeNodeLineVO;
import cn.xq.domain.strategy.model.vo.RuleTreeNodeVO;
import cn.xq.domain.strategy.service.rule.tree.factory.DefaultTreeFactory;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Optional;

/**
 * @description: 规则树测试
 */
@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest
public class LogicTreeTest {

    @Resource
    private DefaultTreeFactory defaultTreeFactory;

    @Test
    public void test_tree_rule(){
        // 1. 构建主规则节点：rule_lock (锁/门槛规则)
        RuleTreeNodeVO rule_lock = RuleTreeNodeVO.builder()
                .treeId(String.valueOf(100000001))
                .ruleKey("rule_lock")
                .ruleDesc("限定用户已完成N次抽奖后解锁")
                .ruleValue("1")
                .treeNodeLineVOList(new ArrayList<RuleTreeNodeLineVO>() {{
                    // 分支 1: 如果满足条件 (EQUAL)，则接管流程 (TAKE_OVER) -> 去往 rule_luck_award
                    add(RuleTreeNodeLineVO.builder()
                            .treeId(String.valueOf(100000001))
                            .ruleNodeFrom("rule_lock")
                            .ruleNodeTo("rule_luck_award")
                            .ruleLimitType(RuleLimitTypeVO.EQUAL)
                            .ruleLimitValue(RuleLogicCheckTypeVO.TAKE_OVER)
                            .build());

                    // 分支 2: 如果不满足条件 (EQUAL - 这里的逻辑可能是指命中了"不通过"的逻辑)，则放行 (ALLOW) -> 去往 rule_stock
                    // 注意：通常 TAKE_OVER 意味着中断并返回结果，ALLOW 意味着继续往下走
                    add(RuleTreeNodeLineVO.builder()
                            .treeId(String.valueOf(100000001))
                            .ruleNodeFrom("rule_lock")
                            .ruleNodeTo("rule_stock")
                            .ruleLimitType(RuleLimitTypeVO.EQUAL)
                            .ruleLimitValue(RuleLogicCheckTypeVO.ALLOW)
                            .build());
                }})
                .build();
;


        // 2. 构建子规则节点：rule_luck_award (幸运奖规则)
        RuleTreeNodeVO rule_luck_award = RuleTreeNodeVO.builder()
                .treeId(String.valueOf(100000001))
                .ruleKey("rule_luck_award")
                .ruleDesc("限定用户已完成N次抽奖后解锁") // 描述似乎复制自上面，实际可能是幸运奖逻辑
                .ruleValue("1")
                .treeNodeLineVOList(null) // 叶子节点，没有后续连线
                .build();

        // 1. 构建 rule_stock 节点 (库存处理规则)
        // 注意：这里有一个分支逻辑，如果满足条件(EQUAL)，则执行接管(TAKE_OVER)并指向 rule_luck_award
        RuleTreeNodeVO rule_stock = RuleTreeNodeVO.builder()
                .treeId(String.valueOf(100000001))
                .ruleKey("rule_stock")
                .ruleDesc("库存处理规则")
                .ruleValue(null) // 库存规则通常不需要硬编码值，可能从配置中心或数据库获取
                .treeNodeLineVOList(new ArrayList<RuleTreeNodeLineVO>() {{
                    add(RuleTreeNodeLineVO.builder()
                            .treeId(String.valueOf(100000001))
                            .ruleNodeFrom("rule_stock")
                            .ruleNodeTo("rule_luck_award")
                            .ruleLimitType(RuleLimitTypeVO.EQUAL)
                            .ruleLimitValue(RuleLogicCheckTypeVO.TAKE_OVER)
                            .build());
                }})
                .build();

        // 2. 初始化规则树对象
        RuleTreeVO ruleTreeVO = new RuleTreeVO();
        ruleTreeVO.setTreeId(String.valueOf(100000001));
        ruleTreeVO.setTreeName("决策树规则：增加dall-e-3画图模型");
        ruleTreeVO.setTreeDesc("决策树规则：增加dall-e-3画图模型");

        // 3. 指定树的根节点（入口）
        // 根据之前的逻辑，程序会先从 rule_lock 开始执行
        ruleTreeVO.setTreeRootRuleNode("rule_lock");

        // 4. 将所有节点挂载到 Map 中
        // 引擎在执行时，会根据 key 从这个 Map 中查找对应的节点逻辑
        ruleTreeVO.setTreeNodeMap(new HashMap<String, RuleTreeNodeVO>() {{
            put("rule_lock", rule_lock);       // 上一张图定义的节点
            put("rule_stock", rule_stock);     // 当前图定义的节点
            put("rule_luck_award", rule_luck_award); // 上一张图定义的节点
        }});


        IDecisionTreeEngine treeEngine = defaultTreeFactory.openLogiceTree(ruleTreeVO);
        DefaultTreeFactory.StrategyAwardVO data = treeEngine.process("xq", 100000L, 1000);
        log.info("测试结果：{}", JSON.toJSONString(data));
    }
}
