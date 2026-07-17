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
}
