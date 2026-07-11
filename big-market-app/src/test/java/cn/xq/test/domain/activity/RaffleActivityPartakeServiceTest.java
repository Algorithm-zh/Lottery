package cn.xq.test.domain.activity;

import cn.xq.domain.activity.model.entity.PartakeRaffleActivityEntity;
import cn.xq.domain.activity.model.entity.UserRaffleOrderEntity;
import cn.xq.domain.activity.service.IRaffleActivityPartakeService;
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
public class RaffleActivityPartakeServiceTest {

    @Resource
    private IRaffleActivityPartakeService raffleActivityPartakeService;

    @Test
    public void test_createOrder(){
        UserRaffleOrderEntity userRaffleOrderEntity = raffleActivityPartakeService.createOrder(PartakeRaffleActivityEntity.builder()
                .userId("xq")
                .activityId(100301L)
                .build());
        log.info("测试结果：{}", userRaffleOrderEntity);
    }
}
