package cn.xq.test.trigger;

import cn.xq.trigger.api.IRaffleStrategyService;
import cn.xq.trigger.api.dto.RaffleAwardListRequestDTO;
import cn.xq.trigger.api.dto.RaffleAwardListResponseDTO;
import cn.xq.trigger.api.dto.RaffleStrategyRuleWeightRequestDTO;
import cn.xq.trigger.api.dto.RaffleStrategyRuleWeightResponseDTO;
import cn.xq.trigger.api.dto.UserActivityAccountRequestDTO;
import cn.xq.types.model.Response;
import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;
import java.util.List;

/**
 * @description: 营销抽奖服务测试
 */

@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest
public class RaffleStrategyControllerTest {

    @Resource
    private IRaffleStrategyService raffleStrategyService;

    @Test
    public void test_queryRaffleAwardList(){
        RaffleAwardListRequestDTO request = RaffleAwardListRequestDTO.builder()
                .userId("xiaofuge")
                .activityId(100301L)
                .build();
        Response<List<RaffleAwardListResponseDTO>> response = raffleStrategyService.queryRaffleAwardList(request);
        log.info("请求参数：{}", JSON.toJSONString(request));
        log.info("测试结果：{}", JSON.toJSONString(response));
    }

    @Test
    public void test_queryRaffleStrategyRuleWeight(){
        RaffleStrategyRuleWeightRequestDTO request = RaffleStrategyRuleWeightRequestDTO.builder()
                .userId("xqq")
                .activityId(100301L)
                .build();
        Response<List<RaffleStrategyRuleWeightResponseDTO>> response = raffleStrategyService.queryRaffleStrategyRuleWeight(request);
        log.info("请求参数：{}", JSON.toJSONString(request));
        log.info("测试结果：{}", JSON.toJSONString(response));
    }
}
