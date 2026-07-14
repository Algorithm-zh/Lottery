package cn.xq.domain.rebate.model.vo;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @description: 行为类型枚举值对象
 */
@Getter
@AllArgsConstructor
public enum BehaviorTypeVO {

    SING("sign", "签到（日历）"),
    OPENAI_PAI("openai_pay", "openai 外部支付完成"),
    ;

    private final String code;
    private final String info;
}
