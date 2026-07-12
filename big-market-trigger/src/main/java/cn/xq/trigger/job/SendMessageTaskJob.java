package cn.xq.trigger.job;

import cn.bugstack.middleware.db.router.strategy.IDBRouterStrategy;
import cn.xq.domain.task.model.entity.TaskEntity;
import cn.xq.domain.task.service.ITaskService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

/**
 * @description: 发送MQ消息任务队列
 */
@Slf4j
@Component
public class SendMessageTaskJob {

    @Resource
    private ITaskService taskService;

    @Resource
    private ThreadPoolExecutor executor;

    @Resource
    private IDBRouterStrategy dbRouter;

    @Scheduled(cron = "0/5 * * * * ?")
    public void exec(){
        // task表分库不分表
        try{
            // 获取分库数量
            int dbCount = dbRouter.dbCount();
            for(int dbIdx = 1; dbIdx <= dbCount; dbIdx++){// 循环扫描所有库表
                int finalDbIdx = dbIdx;
                // 每个库表使用一个线程来操作
                executor.execute(() -> {
                    try{
                        dbRouter.setDBKey(finalDbIdx);
                        dbRouter.setTBKey(0);//只有一个表
                        List<TaskEntity> taskEntities = taskService.queryNoSendMessageTaskList();
                        if(taskEntities.isEmpty())return;

                        // 对没有发送成功的消息重新发送mq消息
                        for (TaskEntity taskEntity : taskEntities) {
                            // 使用线程，提高发送效率，配置的线程池策略为CallerRunsPolicy
                            executor.execute(() -> {
                                try{
                                    taskService.sendMessage(taskEntity);
                                    taskService.updateTaskSendMessageCompleted(taskEntity.getUserId(), taskEntity.getMessageId());
                                }catch (Exception e){
                                    log.error("定时任务，发送mq消息失败 userId:{} topic:{}", taskEntity.getUserId(), taskEntity.getTopic());
                                    taskService.updateTaskSendMessageFail(taskEntity.getUserId(), taskEntity.getMessageId());
                                }
                            });
                        }

                    }finally {
                        dbRouter.clear();
                    }
                });
            }
        }catch (Exception e){
            log.error("定时任务，扫描MQ任务表发现发生消息失败异常", e);
        }finally {
            dbRouter.clear();
        }

    }
}
