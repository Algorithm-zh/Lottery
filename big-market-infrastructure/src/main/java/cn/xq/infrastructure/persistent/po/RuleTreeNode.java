package cn.xq.infrastructure.persistent.po;


import java.util.Date;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 规则树节点
 */
@Data
public class RuleTreeNode {
    @Schema(description="自增ID")
    private Long id;
    @Schema(description="规则树ID")
    private String treeId;
    @Schema(description="规则Key")
    private String ruleKey;
    @Schema(description="规则描述")
    private String ruleDesc;
    @Schema(description="规则比值")
    private String ruleValue;
    @Schema(description="创建时间")
    private Date createTime;
    @Schema(description="更新时间")
    private Date updateTime;
}
