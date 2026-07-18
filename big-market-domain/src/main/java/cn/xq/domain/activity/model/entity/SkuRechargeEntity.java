package cn.xq.domain.activity.model.entity;

import cn.xq.domain.activity.model.vo.OrderTradeTypeVO;
import lombok.Builder;
import lombok.Data;

/**
 * @description: 活动商品充值实体对象
 */
@Data
@Builder
public class SkuRechargeEntity {

    /** 用户ID */
    private String userId;
    /** 商品SKU - activity + activity count */
    private Long sku;
    /** 幂等业务单号，外部谁充值谁传递，保证幂等 */
    private String outBusinessNo;

    private OrderTradeTypeVO orderTradeTypeVO = OrderTradeTypeVO.rebate_no_pay_trade;
}
