package cn.xq.domain.activity.model.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @description: 活动sku库存 key值对象
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ActivitySkuStockKeyVO {

    /**
     * 商品sku
     */
    private Long sku;

    /**
     * 活动id
     */
    private Long activityId;
}
