package cn.xq.infrastructure.persistent.po;


import java.util.Date;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 抽奖策略
 */
@Data
public class Strategy {
    @Schema(description="自增ID")
    private Long id;
    @Schema(description="抽奖策略ID")
    private Integer strategyId;
    @Schema(description="抽奖策略描述")
    private String strategyDesc;
    @Schema(description="策略模型")
    private String ruleModels;
    @Schema(description="创建时间")
    private Date createTime;
    @Schema(description="更新时间")
    private Date updateTime;
}
