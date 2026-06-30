package cn.xq.infrastructure.persistent.po;


import java.util.Date;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 规则树
 */
@Data
public class RuleTree {
    @Schema(description="自增ID")
    private Long id;
    @Schema(description="规则树ID")
    private String treeId;
    @Schema(description="规则树名称")
    private String treeName;
    @Schema(description="规则树描述")
    private String treeDesc;
    @Schema(description="规则树根入口规则")
    private String treeNodeRuleKey;
    @Schema(description="创建时间")
    private Date createTime;
    @Schema(description="更新时间")
    private Date updateTime;
}
