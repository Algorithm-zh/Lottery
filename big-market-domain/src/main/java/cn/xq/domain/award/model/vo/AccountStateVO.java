package cn.xq.domain.award.model.vo;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @description: 账户状态枚举
 */
@Getter
@AllArgsConstructor
public enum AccountStateVO {

    open("open", "开启"),
    close("close", "冻结"),
    ;

    private final String code;
    private final String info;
}
