package cn.xq.test.credit;

import cn.xq.domain.credit.model.entity.TradeEntity;
import cn.xq.domain.credit.model.vo.TradeNameVO;
import cn.xq.domain.credit.model.vo.TradeTypeVO;
import cn.xq.domain.credit.service.ICreditAdjustService;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.concurrent.CountDownLatch;

/**
 * @description: TODO
 */

@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest
public class CreditAdjustServiceTest {

    @Resource
    private ICreditAdjustService creditAdjustService;

    @Test
    public void test_createOrder_forward(){
        TradeEntity tradeEntity = TradeEntity.builder()
                .userId("xq")
                .tradeName(TradeNameVO.REBATE)
                .tradeType(TradeTypeVO.FORWARD)
                .amount(new BigDecimal("10.19"))
                .outBusinessNo("100009900003")
                .build();
        creditAdjustService.createOrder(tradeEntity);
    }

    @Test
    public void test_createOrder_reverse(){
        TradeEntity tradeEntity = TradeEntity.builder()
                .userId("xq")
                .tradeName(TradeNameVO.REBATE)
                .tradeType(TradeTypeVO.REVERSE)
                .amount(new BigDecimal("-10.19"))
                .outBusinessNo("200009900003")
                .build();
        creditAdjustService.createOrder(tradeEntity);
    }


    @Test
    public void test_createOrder_pay() throws InterruptedException {
        TradeEntity tradeEntity = TradeEntity.builder()
                .userId("xiaofuge")
                .tradeName(TradeNameVO.CONVERT_SKU)
                .tradeType(TradeTypeVO.REVERSE)
                .amount(new BigDecimal("-1.68"))
                .outBusinessNo("70009240611002")
                .build();
        creditAdjustService.createOrder(tradeEntity);
        new CountDownLatch(1).await();
    }
}
