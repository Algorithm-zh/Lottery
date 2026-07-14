package cn.xq.trigger.job;

import cn.xq.domain.activity.model.vo.ActivitySkuStockKeyVO;
import cn.xq.domain.activity.service.IRaffleActivitySkuStockService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;


/**
 * @description: 更新活动sku库存任务
 */
@Slf4j
@Component
public class UpdateActivitySkuStockJob {

    @Resource
    private IRaffleActivitySkuStockService skuStock;

    @Scheduled(cron = "0/5 * * * * ?")
    public void exec(){
        try{
            log.info("定时任务，更新活动sku库存【延迟队列获取，降低对数据库的更新频次， 不要产生竞争】");
            List<ActivitySkuStockKeyVO> activitySkuStockKeyVOS = skuStock.takeQueueValue();
            if(activitySkuStockKeyVOS.isEmpty())return;
            for (ActivitySkuStockKeyVO activitySkuStockKeyVO : activitySkuStockKeyVOS) {
                log.info("定时任务，更新活动sku库存任务，sku：{}, activityId:{}", activitySkuStockKeyVO.getSku(), activitySkuStockKeyVO.getActivityId());
                skuStock.updateActivitySkuStock(activitySkuStockKeyVO.getSku());
            }
        }catch (Exception e){
            log.error("定时任务，更新活动sku库存任务异常", e);
        }
    }
}
