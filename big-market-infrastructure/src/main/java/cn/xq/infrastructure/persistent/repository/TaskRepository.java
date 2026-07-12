package cn.xq.infrastructure.persistent.repository;

import cn.xq.domain.task.model.entity.TaskEntity;
import cn.xq.domain.task.repository.ITaskRepository;
import cn.xq.infrastructure.event.EventPublisher;
import cn.xq.infrastructure.persistent.dao.ITaskDao;
import cn.xq.infrastructure.persistent.po.Task;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @description: 任务服务仓储实现
 */
@Repository
public class TaskRepository implements ITaskRepository {

    @Resource
    private ITaskDao taskDao;

    @Resource
    private EventPublisher eventPublisher;

    @Override
    public List<TaskEntity> queryNoSendMessageTaskList() {
        List<Task> tasks = taskDao.queryNoSendMessageTaskList();
        List<TaskEntity> taskEntities = new ArrayList<>(tasks.size());
        tasks.forEach(task -> taskEntities.add(
                TaskEntity.builder()
                    .userId(task.getUserId())
                    .messageId(task.getMessageId())
                    .topic(task.getTopic())
                    .message(task.getMessage())
                    .build()
        ));

        return taskEntities;
    }

    @Override
    public void sendMessage(TaskEntity taskEntity) {
        eventPublisher.publish(taskEntity.getTopic(), taskEntity.getMessage());
    }

    @Override
    public void updateTaskSendMessageCompleted(String userId, String messageId) {
        Task taskReq = Task.builder()
                .userId(userId)
                .messageId(messageId)
                .build();
        taskDao.updateTaskSendMessageCompleted(taskReq);
    }

    @Override
    public void updateTaskSendMessageFail(String userId, String messageId) {
        Task taskReq = Task.builder()
                .userId(userId)
                .messageId(messageId)
                .build();
        taskDao.updateTaskSendMessageFail(taskReq);
    }
}
