package cn.xq.infrastructure.persistent.po;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * 抽奖活动账户流水表
 */
@Data
public class RaffleActivityAccountFlow {
    @Schema(description="自增ID")
    private Integer id;
    @Schema(description="用户ID")
    private String userId;
    @Schema(description="活动ID")
    private Long activityId;
    @Schema(description="总次数")
    private Integer totalCount;
    @Schema(description="日次数")
    private Integer dayCount;
    @Schema(description="月次数")
    private Integer monthCount;
    @Schema(description="流水ID - 生成的唯一ID")
    private String flowId;
    @Schema(description="流水渠道（activity-活动领取、sale-购买、redeem-兑换、free-免费赠送）")
    private String flowChannel;
    @Schema(description="业务ID（外部透传，活动ID、订单ID）")
    private String bizId;
    @Schema(description="创建时间")
    private Date createTime;
    @Schema(description="更新时间")
    private Date updateTime;
}
