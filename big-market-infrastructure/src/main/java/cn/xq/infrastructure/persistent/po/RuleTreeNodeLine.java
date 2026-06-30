package cn.xq.infrastructure.persistent.po;


import java.util.Date;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 规则树节点连线表
 */
@Data
public class RuleTreeNodeLine {
    @Schema(description="自增ID")
    private Long id;
    @Schema(description="规则树ID")
    private String treeId;
    @Schema(description="规则Key节点 From")
    private String ruleNodeFrom;
    @Schema(description="规则Key节点 To")
    private String ruleNodeTo;
    @Schema(description="限定类型；1:=;2:>;3:<;4:>=;5<=;6:enum[枚举范围];")
    private String ruleLimitType;
    @Schema(description="限定值（到下个节点）")
    private String ruleLimitValue;
    @Schema(description="创建时间")
    private Date createTime;
    @Schema(description="更新时间")
    private Date updateTime;
}
