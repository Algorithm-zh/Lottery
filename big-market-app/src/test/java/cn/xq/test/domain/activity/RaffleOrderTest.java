package cn.xq.test.domain.activity;

import cn.xq.domain.activity.model.entity.ActivityOrderEntity;
import cn.xq.domain.activity.model.entity.ActivityShopCartEntity;
import cn.xq.domain.activity.model.entity.SkuRechargeEntity;
import cn.xq.domain.activity.service.IRaffleOrder;
import cn.xq.domain.activity.service.armory.IActivityArmory;
import cn.xq.types.exception.AppException;
import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RandomStringUtils;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;
import java.util.concurrent.CountDownLatch;

/**
 * @description: 抽奖活动订单单测
 */
@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest
public class RaffleOrderTest {

    @Resource
    private IRaffleOrder raffleOrder;

    @Resource
    private IActivityArmory activityArmory;

    @Before
    public void setUp(){
        log.info("装配活动：{}", activityArmory.assembleActivitySku(9011L));
    }

    @Test
    public void test_createSkuRechargeOrder_duplicate(){
        SkuRechargeEntity skuRechargeEntity = SkuRechargeEntity.builder()
                .userId("xq")
                .sku(9011L)
                .outBusinessNo("700091009113")
                .build();
        String orderId = raffleOrder.createSkuRechargeOrder(skuRechargeEntity);
        log.info("测试结果：{}", orderId);
    }


    /**
     * 测试库存消耗和最终一致更新
     * 1. raffle_activity_sku 库表库存可以设置20个
     * 2. 清空redis缓存
     * 3. for 循环20此，消耗完库存，最终剩余0
     */
    @Test
    public void test_createSkuRechargeOrder() throws InterruptedException {
        for (int i = 0; i < 20; i++) {
            try{
                SkuRechargeEntity skuRechargeEntity = SkuRechargeEntity.builder()
                        .userId("xq")
                        .sku(9011L)
                        .outBusinessNo(RandomStringUtils.randomNumeric(12))
                        .build();
                String orderId = raffleOrder.createSkuRechargeOrder(skuRechargeEntity);
                log.info("测试结果：{}", orderId);
            }catch (AppException e){
                log.warn(e.getInfo());
            }
        }
        new CountDownLatch(1).await();
    }
}
