package cn.xq.infrastructure.persistent.po;


import java.math.BigDecimal;
import java.util.Date;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 用户积分账户
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserCreditAccount {
    @Schema(description="自增ID")
    private Long id;
    @Schema(description="用户ID")
    private String userId;
    @Schema(description="总积分，显示总账户值，记得一个人获得的总积分")
    private BigDecimal totalAmount;
    @Schema(description="可用积分，每次扣减的值")
    private BigDecimal availableAmount;
    @Schema(description="账户状态【open - 可用，close - 冻结】")
    private String accountStatus;
    @Schema(description="创建时间")
    private Date createTime;
    @Schema(description="更新时间")
    private Date updateTime;
}
