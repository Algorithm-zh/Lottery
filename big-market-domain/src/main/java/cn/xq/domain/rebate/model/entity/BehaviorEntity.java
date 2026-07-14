package cn.xq.domain.rebate.model.entity;

import cn.xq.domain.rebate.model.vo.BehaviorTypeVO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @description: 行为实体
 */
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BehaviorEntity {

    private String userId;

    private BehaviorTypeVO behaviorTypeVO;

    private String outBusinessNo;
}
