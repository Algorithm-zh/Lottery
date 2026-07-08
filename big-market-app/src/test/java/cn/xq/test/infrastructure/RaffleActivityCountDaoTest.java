package cn.xq.test.infrastructure;

import cn.xq.infrastructure.persistent.dao.IRaffleActivityCountDao;
import cn.xq.infrastructure.persistent.po.RaffleActivityCount;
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
public class RaffleActivityCountDaoTest {

    @Resource
    private IRaffleActivityCountDao raffleActivityCountDao;

    @Test
    public void test_queryRaffleActivityCountByActivityCountId(){

        RaffleActivityCount raffleActivityCount = raffleActivityCountDao.queryRaffleActivityCountByActivityCountId(11101L);
        log.info("抽奖活动次数：{}", JSON.toJSONString(raffleActivityCount));

    }
}
