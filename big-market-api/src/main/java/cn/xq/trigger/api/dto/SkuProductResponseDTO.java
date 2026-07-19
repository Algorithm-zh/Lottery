package cn.xq.trigger.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @description: TODO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SkuProductResponseDTO implements Serializable {

    /**
     * 商品sku - 把每一个组合当做一个商品
     */
    private Long sku;
    /**
     * 活动ID
     */
    private Long activityId;
    /**
     * 活动个人参与次数ID
     */
    private Long activityCountId;
    /**
     * 商品库存
     */
    private Integer stockCount;
    /**
     * 剩余库存
     */
    private Integer stockCountSurplus;
    /**
     * 商品金额【积分】
     */
    private BigDecimal productAmount;

    /**
     * 活动参与次数
     */
    private ActivityCount activityCount;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ActivityCount{
        /**
         * 总次数
         */
        private Integer totalCount;
        /**
         * 日次数
         */
        private Integer dayCount;
        /**
         * 月次数
         */
        private Integer monthCount;
    }
}
