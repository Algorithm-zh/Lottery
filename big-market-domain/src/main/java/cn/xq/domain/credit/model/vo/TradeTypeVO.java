package cn.xq.domain.credit.model.vo;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @description: 交易类型值对象
 */
@Getter
@AllArgsConstructor
public enum TradeTypeVO {

    FORWARD("forward", "正向交易， + 积分"),
    REVERSE("reverse", "逆向交易， - 积分"),
    ;

    private final String code;
    private final String info;
}
