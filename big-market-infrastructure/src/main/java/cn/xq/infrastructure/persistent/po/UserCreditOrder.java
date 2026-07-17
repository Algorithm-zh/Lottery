package cn.xq.infrastructure.persistent.po;


import java.math.BigDecimal;
import java.util.Date;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 用户积分订单表
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserCreditOrder {
    @Schema(description="自增ID")
    private Long id;
    @Schema(description="用户ID")
    private String userId;
    @Schema(description="订单ID")
    private String orderId;
    @Schema(description="交易名称")
    private String tradeName;
    @Schema(description="交易类型；forward-正向、reverse-逆向")
    private String tradeType;
    @Schema(description="交易金额")
    private BigDecimal tradeAmount;
    @Schema(description="业务仿重ID - 外部透传。返利、行为等唯一标识")
    private String outBusinessNo;
    @Schema(description="创建时间")
    private Date createTime;
    @Schema(description="更新时间")
    private Date updateTime;
}
