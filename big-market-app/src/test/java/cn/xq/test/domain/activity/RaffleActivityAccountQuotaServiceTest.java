package cn.xq.test.domain.activity;

import cn.xq.domain.activity.model.entity.SkuRechargeEntity;
import cn.xq.domain.activity.model.entity.UnpaidActivityOrderEntity;
import cn.xq.domain.activity.model.vo.OrderTradeTypeVO;
import cn.xq.domain.activity.service.IRaffleActivityAccountQuotaService;
import cn.xq.domain.activity.service.armory.IActivityArmory;
import cn.xq.types.exception.AppException;
import com.alibaba.fastjson2.JSON;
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
public class RaffleActivityAccountQuotaServiceTest {

    @Resource
    private IRaffleActivityAccountQuotaService raffleOrder;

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
                .orderTradeTypeVO(OrderTradeTypeVO.rebate_no_pay_trade)
                .build();
        UnpaidActivityOrderEntity unpaidActivityOrder = raffleOrder.createOrder(skuRechargeEntity);
        log.info("测试结果：{}", JSON.toJSONString(unpaidActivityOrder));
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
                        .orderTradeTypeVO(OrderTradeTypeVO.rebate_no_pay_trade)
                        .build();
                UnpaidActivityOrderEntity unpaidActivityOrder = raffleOrder.createOrder(skuRechargeEntity);
                log.info("测试结果：{}", JSON.toJSONString(unpaidActivityOrder));
            }catch (AppException e){
                log.warn(e.getInfo());
            }
        }
        new CountDownLatch(1).await();
    }

    @Test
    public void test_credit_pay_trade(){
        SkuRechargeEntity skuRechargeEntity = SkuRechargeEntity.builder()
                .userId("xiaofuge")
                .sku(9011L)
                .outBusinessNo("70009240611002")
                .orderTradeTypeVO(OrderTradeTypeVO.credit_pay_trade)
                .build();
        UnpaidActivityOrderEntity unpaidActivityOrder = raffleOrder.createOrder(skuRechargeEntity);
        log.info("测试结果：{}", JSON.toJSONString(unpaidActivityOrder));
    }
}
