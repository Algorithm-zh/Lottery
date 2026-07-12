package cn.xq.infrastructure.persistent.po;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * mq任务表
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Task {
    @Schema(description="自增ID")
    private Integer id;
    @Schema(description = "用户id")
    private String userId;
    @Schema(description = "消息id")
    private String messageId;
    @Schema(description="消息主题")
    private String topic;
    @Schema(description="消息主体")
    private String message;
    @Schema(description="任务状态；create-创建、completed-完成、fail-失败")
    private String state;
    @Schema(description="创建时间")
    private Date createTime;
    @Schema(description="更新时间")
    private Date updateTime;
}
