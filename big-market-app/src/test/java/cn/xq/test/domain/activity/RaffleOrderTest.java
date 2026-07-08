package cn.xq.test.domain.activity;

import cn.xq.domain.activity.model.entity.ActivityOrderEntity;
import cn.xq.domain.activity.model.entity.ActivityShopCartEntity;
import cn.xq.domain.activity.model.entity.SkuRechargeEntity;
import cn.xq.domain.activity.service.IRaffleOrder;
import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;

/**
 * @description: 抽奖活动订单单测
 */
@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest
public class RaffleOrderTest {

    @Resource
    private IRaffleOrder raffleOrder;

    @Test
    public void test_createRaffleActivityOrder(){
        ActivityShopCartEntity activityShopCartEntity = ActivityShopCartEntity.builder()
                .userId("xq")
                .sku(9011L)
                .build();
        ActivityOrderEntity activityOrderEntity = raffleOrder.createRaffleActivityOrder(activityShopCartEntity);
        log.info("测试结果：{}", JSON.toJSONString(activityOrderEntity));
    }

    @Test
    public void test_createSkuRechargeOrder(){
        SkuRechargeEntity skuRechargeEntity = SkuRechargeEntity.builder()
                .userId("xq")
                .sku(9011L)
                .outBusinessNo("700091009113")
                .build();
        String orderId = raffleOrder.createSkuRechargeOrder(skuRechargeEntity);
        log.info("测试结果：{}", orderId);
    }
}
