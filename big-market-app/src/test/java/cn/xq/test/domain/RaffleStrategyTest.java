package cn.xq.test.domain;

import cn.xq.domain.strategy.model.entity.RaffleAwardEntity;
import cn.xq.domain.strategy.model.entity.RaffleFactorEntity;
import cn.xq.domain.strategy.service.IRaffleStrategy;
import cn.xq.domain.strategy.service.armory.IStrategyArmory;
import cn.xq.domain.strategy.service.rule.filter.impl.RuleLockLogicFilter;
import cn.xq.domain.strategy.service.rule.filter.impl.RuleWeightLogicFilter;
import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.util.ReflectionTestUtils;

import javax.annotation.Resource;

/**
 * @description: TODO
 */
@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest
public class RaffleStrategyTest {

    @Resource
    private IStrategyArmory strategyArmory;

    @Resource
    private IRaffleStrategy raffleStrategy;

    @Resource
    private RuleWeightLogicFilter ruleWeightLogicFilter;

    @Autowired
    private RuleLockLogicFilter ruleLockLogicFilter;

    @Before
    public void setUp(){
        log.info("测试结果：{}", strategyArmory.assembleLotteryStrategy(100001L));
        log.info("测试结果：{}", strategyArmory.assembleLotteryStrategy(100002L));
        log.info("测试结果：{}", strategyArmory.assembleLotteryStrategy(100003L));
        ReflectionTestUtils.setField(ruleWeightLogicFilter, "userScore", 45000L);
        ReflectionTestUtils.setField(ruleLockLogicFilter, "userRaffleCount", 10L);
    }

    @Test
    public void test_performRaffle(){
        RaffleFactorEntity raffleFactorEntity = RaffleFactorEntity.builder()
                .userId("xq")
                .strategyId(100001L)
                .build();
        RaffleAwardEntity raffleAwardEntity = raffleStrategy.performRaffle(raffleFactorEntity);

        log.info("权重抽奖 请求参数：{}", JSON.toJSONString(raffleFactorEntity));
        log.info("权重抽奖 测试结果：{}", JSON.toJSONString(raffleAwardEntity));
    }

    @Test
    public void test_performRaffle_backlist(){
        RaffleFactorEntity raffleFactorEntity = RaffleFactorEntity.builder()
                .userId("user001")
                .strategyId(100001L)
                .build();
        RaffleAwardEntity raffleAwardEntity = raffleStrategy.performRaffle(raffleFactorEntity);

        log.info("黑名单 请求参数：{}", JSON.toJSONString(raffleFactorEntity));
        log.info("黑名单 测试结果：{}", JSON.toJSONString(raffleAwardEntity));
    }

    /**
     * 次数锁校验测试：验证“抽奖n次后解锁”的逻辑
     *
     * 测试场景说明：
     * 针对 10003 策略（或修改后的 10003），其中部分奖品配置了 rule_lock 规则。
     * 例如：奖品ID 107 需要“抽奖1次后解锁”，奖品ID 108 需要“抽奖2次后解锁”。
     *
     * 验证方法：
     * 你可以通过调整 @Before 的 setUp 方法中个人抽奖次数来验证逻辑是否生效。
     * 示例操作：
     * 1. 最开始设置 userRaffleCount 为 0 -> 预期无法抽中需解锁的奖品。
     * 2. 之后设置 userRaffleCount 为 10 -> 预期可以正常抽中所有奖品。
     *
     * 代码示例（在 setUp 中）：
     * ReflectionTestUtils.setField(ruleLockLogicFilter, "userRaffleCount", 10L);
     */
    @Test
    public void test_raffle_center_rule_lock() {
        RaffleFactorEntity raffleFactorEntity = RaffleFactorEntity.builder()
                .userId("xq")
                .strategyId(100003L)
                .build();

        RaffleAwardEntity raffleAwardEntity = raffleStrategy.performRaffle(raffleFactorEntity);

        log.info("请求参数: {}", JSON.toJSONString(raffleFactorEntity));
        log.info("测试结果: {}", JSON.toJSONString(raffleAwardEntity));
    }
}
