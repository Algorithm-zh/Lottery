package cn.xq.domain.activity.repository;

import cn.xq.domain.activity.model.aggregate.CreatePartakeOrderAggregate;
import cn.xq.domain.activity.model.aggregate.CreateQuotaOrderAggregate;
import cn.xq.domain.activity.model.entity.ActivityAccountDayEntity;
import cn.xq.domain.activity.model.entity.ActivityAccountEntity;
import cn.xq.domain.activity.model.entity.ActivityAccountMonthEntity;
import cn.xq.domain.activity.model.entity.ActivityCountEntity;
import cn.xq.domain.activity.model.entity.ActivityEntity;
import cn.xq.domain.activity.model.entity.ActivitySkuEntity;
import cn.xq.domain.activity.model.entity.DeliveryOrderEntity;
import cn.xq.domain.activity.model.entity.PartakeRaffleActivityEntity;
import cn.xq.domain.activity.model.entity.UserRaffleOrderEntity;
import cn.xq.domain.activity.model.vo.ActivitySkuStockKeyVO;

import java.util.Date;
import java.util.List;

/**
 * @description 活动仓储接口
 */
public interface IActivityRepository {
    ActivitySkuEntity queryActivitySku(Long sku);

    ActivityEntity queryRaffleActivityByActivityId(Long activityId);

    ActivityCountEntity queryRaffleActivityCountByActivityCountId(Long activityCountId);

    void doSaveNoPayOrder(CreateQuotaOrderAggregate createQuotaOrderAggregate);

    void doSaveCreditPayOrder(CreateQuotaOrderAggregate createQuotaOrderAggregate);

    void cacheActivitySkuStockCount(String cacheKey, Integer stockCount);

    boolean subtractionActivitySkuStock(Long sku, String cacheKey, Date endDateTime);

    void activitySkuStockConsumeSendQueue(ActivitySkuStockKeyVO build);

    List<ActivitySkuStockKeyVO> takeQueueValue();

    void clearQueueValue(Long sku);

    void updateActivitySkuStock(Long sku);

    void clearActivitySkuStock(Long sku);

    void saveCreatePartakeOrderAggregate(CreatePartakeOrderAggregate createPartakeOrderAggregate);

    UserRaffleOrderEntity queryNoUsedRaffleOrder(PartakeRaffleActivityEntity partakeRaffleActivityEntity);

    ActivityAccountEntity queryActivityAccountByUserId(String userId, Long activityId);

    ActivityAccountMonthEntity queryActivityAccountMonthByUserId(String userId, Long activityId, String month);

    ActivityAccountDayEntity queryActivityAccountDayByUserId(String userId, Long activityId, String day);

    List<ActivitySkuEntity> queryActivitySkuListByActivityId(Long activityId);

    Integer queryRaffleActivityAccountDayPartakeCount(Long activityId, String userId);

    ActivityAccountEntity queryActivityAccountEntity(Long activityId, String userId);

    Integer queryRaffleActivityAccountPartakeCount(Long activityId, String userId);

    void updateOrder(DeliveryOrderEntity deliveryOrderEntity);
}
