package cn.xq.test.domain.rebate;

import cn.xq.domain.rebate.model.entity.BehaviorEntity;
import cn.xq.domain.rebate.model.vo.BehaviorTypeVO;
import cn.xq.domain.rebate.service.IBehaviorRebateService;
import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/**
 * @description: TODO
 */
@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest
public class BehaviorRebateServiceTest {

    @Resource
    private IBehaviorRebateService behaviorRebateService;

    @Test
    public void test_createOrder() throws InterruptedException {
        BehaviorEntity behaviorEntity = BehaviorEntity.builder()
                .userId("xiaofuge")
                .behaviorTypeVO(BehaviorTypeVO.SING)
                .outBusinessNo("20260720")
                .build();
        List<String> orderIds = behaviorRebateService.createOrder(behaviorEntity);
        log.info("请求参数: {}", JSON.toJSONString(behaviorEntity));
        log.info("测试结果: {}", JSON.toJSONString(orderIds));

        new CountDownLatch(1).await();
    }
}
