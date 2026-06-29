package cn.xq.domain.strategy.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * @description: 规则树对象
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RuleTreeVO {

    /** 规则树ID*/
    private Integer treeId;

    /** 规则树名称*/
    private String treeName;

    /** 规则树描述*/
    private String treeDesc;

    /** 规则树根节点*/
    private String treeRootRuleNode;//标记根节点方便后续找


    /** 规则节点*/
    private Map<String, RuleTreeNodeVO> treeNodeMap;
}
