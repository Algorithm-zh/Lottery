package cn.xq.domain.activity.model.vo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

/**
 * @description 订单状态枚举值对象（用于描述对象属性的值，如枚举，不影响数据库操作的对象，无生命周期）
 */
@Getter
@AllArgsConstructor
public enum OrderStateVO {

    completed("completed", "完成"),
    wait_pay("wait_pay", "待支付"),
    ;

    private final String code;
    private final String desc;

}
