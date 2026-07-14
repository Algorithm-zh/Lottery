package cn.xq.domain.activity.service;

import cn.xq.domain.activity.model.vo.ActivitySkuStockKeyVO;

import java.util.List;

/**
 * @description: 活动sku库存处理接口
 */
public interface IRaffleActivitySkuStockService {

    /**
     * 获取活动sku库存消耗队列
     *
     * @return 奖品库存key信息
     * @throws InterruptedException 异常
     */
    List<ActivitySkuStockKeyVO> takeQueueValue() throws InterruptedException;

    /**
     * 清空活动sku库存消耗队列
     */
    void clearQueueValue(Long sku);

    /**
     * 延迟队列 + 任务趋势更新活动sku库存
     *
     * @param sku 活动商品
     */
    void updateActivitySkuStock(Long sku);

    /**
     *
     * 缓存库存已经消耗完毕，清空数据库库存
     *
     * @param sku 活动商品
     */
    void clearActivitySkuStock(Long sku);
}
