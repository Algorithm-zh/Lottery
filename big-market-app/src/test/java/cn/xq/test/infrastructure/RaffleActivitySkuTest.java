package cn.xq.test.infrastructure;

import cn.xq.infrastructure.persistent.dao.IRaffleActivityCountDao;
import cn.xq.infrastructure.persistent.dao.IRaffleActivitySkuDao;
import cn.xq.infrastructure.persistent.po.RaffleActivityCount;
import cn.xq.infrastructure.persistent.po.RaffleActivitySku;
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
public class RaffleActivitySkuTest {

    @Resource
    private IRaffleActivitySkuDao raffleActivitySkuDao;

    @Test
    public void test_queryRaffleActivityCountByActivityCountId(){

        RaffleActivitySku raffleActivitySku = raffleActivitySkuDao.queryActivitySku(9011L);
        log.info("sku:{}", JSON.toJSONString(raffleActivitySku));

    }
}
