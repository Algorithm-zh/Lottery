package cn.xq.domain.credit.model.entity;

import cn.xq.domain.award.model.vo.TaskStateVO;
import cn.xq.domain.credit.model.event.CreditAdjustSuccessMessageEvent;
import cn.xq.types.event.BaseEvent;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @description: 任务实体对象
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TaskEntity {

    /** 用户ID */
    private String userId;
    /** 主题 */
    private String topic;
    /** 消息ID */
    private String messageId;
    /** 消息主体 */
    private BaseEvent.EventMessage<CreditAdjustSuccessMessageEvent.CreditAdjustSuccessMessage> message;
    /** 任务状态: create-创建、completed-完成、fail-失败 */
    private TaskStateVO state;

}
