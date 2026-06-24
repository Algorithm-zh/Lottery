package cn.xq.infrastructure.persistent.po;


import java.util.Date;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 奖品转储表
 */
@Data
public class Award {
    @Schema(description="自增ID")
    private Long id;
    @Schema(description="抽奖奖品ID-内部流转使用")
    private Integer awardId;
    @Schema(description="奖品对接标识-每一个都是一个对应的发奖策略")
    private String awardKey;
    @Schema(description="奖品配置信息")
    private String awardConfig;
    @Schema(description="奖品内容描述")
    private String awardDesc;
    @Schema(description="创建时间")
    private Date createTime;
    @Schema(description="修改时间")
    private Date updateTime;
}
