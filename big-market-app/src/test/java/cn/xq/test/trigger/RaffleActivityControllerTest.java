package cn.xq.test.trigger;

import cn.xq.trigger.api.IRaffleActivityService;
import cn.xq.trigger.api.dto.ActivityDrawRequestDTO;
import cn.xq.trigger.api.dto.ActivityDrawResponseDTO;
import cn.xq.trigger.api.dto.UserActivityAccountRequestDTO;
import cn.xq.trigger.api.dto.UserActivityAccountResponseDTO;
import cn.xq.types.model.Response;
import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;

/**
 * @description: TODO
 */
@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest
public class RaffleActivityControllerTest {

    @Resource
    private IRaffleActivityService raffleActivityService;

    @Test
    public void test_armory(){
        Response<Boolean> response = raffleActivityService.armory(100301L);
        log.info("测试结果：{}", JSON.toJSONString(response));
    }

    @Test
    public void test_calendarSignRebate(){
        Response<Boolean> response = raffleActivityService.calendarSignRebate("xqq");
        log.info("测试结果：{}", JSON.toJSONString(response));
    }


    @Test
    public void test_isCalendarSignRebate(){
        Response<Boolean> response = raffleActivityService.isCalendarSignRebate("xqq");
        log.info("测试结果：{}", JSON.toJSONString(response));
    }

    @Test
    public void test_draw(){
        ActivityDrawRequestDTO request = new ActivityDrawRequestDTO();
        request.setActivityId(100301L);
        request.setUserId("xiaofuge");
        Response<ActivityDrawResponseDTO> response = raffleActivityService.draw(request);
        log.info("请求参数：{}", JSON.toJSONString(request));
        log.info("测试结果：{}", JSON.toJSONString(response));
    }

    @Test
    public void test_queryUserActivityAccount(){
        UserActivityAccountRequestDTO request = UserActivityAccountRequestDTO.builder()
                .activityId(100301L)
                .userId("xqq")
                .build();

        Response<UserActivityAccountResponseDTO> response = raffleActivityService.queryUserActivityAccount(request);
        log.info("请求参数：{}", JSON.toJSONString(request));
        log.info("测试结果：{}", JSON.toJSONString(response));
    }

}
