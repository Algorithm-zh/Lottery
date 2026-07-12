package cn.xq.domain.award.model.entity;

import cn.xq.domain.award.event.SendAwardMessageEvent;
import cn.xq.domain.award.model.vo.TaskStateVO;
import cn.xq.types.event.BaseEvent;
import io.swagger.v3.oas.annotations.media.Schema;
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

    /** 用户id */
    private String userId;
    /** 消息id */
    private String messageId;
    /** 消息主题 */
    private String topic;
    /** 消息主体 */
    private BaseEvent.EventMessage<SendAwardMessageEvent.SendAwardMessage> message;
    /** 任务状态；create-创建、completed-完成、fail-失败 */
    private TaskStateVO state;

}
