package cn.xq.infrastructure.persistent.po;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * mq任务表
 */
@Data
public class Task {
    @Schema(description="自增ID")
    private Integer id;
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
