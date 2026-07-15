package cn.xq.infrastructure.persistent.repository;

import cn.bugstack.middleware.db.router.strategy.IDBRouterStrategy;
import cn.xq.domain.rebate.model.aggregate.BehaviorRebateAggregate;
import cn.xq.domain.rebate.model.entity.BehaviorRebateOrderEntity;
import cn.xq.domain.rebate.model.entity.TaskEntity;
import cn.xq.domain.rebate.model.vo.BehaviorTypeVO;
import cn.xq.domain.rebate.model.vo.DailyBehaviorRebateVO;
import cn.xq.domain.rebate.repository.IBehaviorRebateRepository;
import cn.xq.infrastructure.event.EventPublisher;
import cn.xq.infrastructure.persistent.dao.IDailyBehaviorRebateDao;
import cn.xq.infrastructure.persistent.dao.ITaskDao;
import cn.xq.infrastructure.persistent.dao.IUserBehaviorRebateOrderDao;
import cn.xq.infrastructure.persistent.po.DailyBehaviorRebate;
import cn.xq.infrastructure.persistent.po.Task;
import cn.xq.infrastructure.persistent.po.UserBehaviorRebateOrder;
import cn.xq.types.enums.ResponseCode;
import cn.xq.types.exception.AppException;
import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.support.TransactionTemplate;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

/**
 * @description: 行为返利服务仓储实现
 */
@Slf4j
@Repository
public class BehaviorRebateRepository implements IBehaviorRebateRepository {

    @Resource
    private IDailyBehaviorRebateDao dailyBehaviorRebateDao;

    @Resource
    private IUserBehaviorRebateOrderDao userBehaviorRebateOrderDao;

    @Resource
    private ITaskDao taskDao;

    @Resource
    private IDBRouterStrategy dbRouter;

    @Resource
    private TransactionTemplate transactionTemplate;

    @Resource
    private EventPublisher eventPublisher;

    @Resource
    private ThreadPoolExecutor executor;


    @Override
    public List<DailyBehaviorRebateVO> queryDailBehaviorRebateConfig(BehaviorTypeVO behaviorTypeVO) {
        List<DailyBehaviorRebate> dailyBehaviorRebateS = dailyBehaviorRebateDao.queryDailyBehaviorRebateByBehaviorType(behaviorTypeVO.getCode());
        List<DailyBehaviorRebateVO> dailyBehaviorRebateVOS = new ArrayList<>();
        for (DailyBehaviorRebate dailyBehaviorRebate : dailyBehaviorRebateS) {
            DailyBehaviorRebateVO dailyBehaviorRebateVO = DailyBehaviorRebateVO.builder()
                        .behaviorType(dailyBehaviorRebate.getBehaviorType())
                        .rebateDesc(dailyBehaviorRebate.getRebateDesc())
                        .rebateType(dailyBehaviorRebate.getRebateType())
                        .rebateConfig(dailyBehaviorRebate.getRebateConfig())
                        .build();
            dailyBehaviorRebateVOS.add(dailyBehaviorRebateVO);
        }
        return dailyBehaviorRebateVOS;
    }

    @Override
    public void saveUserRebateRecord(String userId, List<BehaviorRebateAggregate> behaviorRebateAggregates) {
        try{
            dbRouter.doRouter(userId);
            transactionTemplate.execute(status -> {
                try{
                    for (BehaviorRebateAggregate behaviorRebateAggregate : behaviorRebateAggregates) {
                        BehaviorRebateOrderEntity behaviorRebateOrderEntity = behaviorRebateAggregate.getBehaviorRebateOrderEntity();

                        // 用户行为返利订单对象
                        UserBehaviorRebateOrder userBehaviorRebateOrder = UserBehaviorRebateOrder.builder()
                                                .userId(behaviorRebateOrderEntity.getUserId())
                                                .orderId(behaviorRebateOrderEntity.getOrderId())
                                                .behaviorType(behaviorRebateOrderEntity.getBehaviorType())
                                                .rebateDesc(behaviorRebateOrderEntity.getRebateDesc())
                                                .rebateType(behaviorRebateOrderEntity.getRebateType())
                                                .rebateConfig(behaviorRebateOrderEntity.getRebateConfig())
                                                .outBusinessNo(behaviorRebateOrderEntity.getOutBusinessNo())
                                                .bizId(behaviorRebateOrderEntity.getBizId())
                                                .build();
                        userBehaviorRebateOrderDao.insert(userBehaviorRebateOrder);

                        // 任务对象
                        TaskEntity taskEntity = behaviorRebateAggregate.getTaskEntity();
                        Task task = Task.builder()
                                                .userId(taskEntity.getUserId())
                                                .messageId(taskEntity.getMessageId())
                                                .topic(taskEntity.getTopic())
                                                .message(JSON.toJSONString(taskEntity.getMessage()))
                                                .state(taskEntity.getState().getCode())
                                                .build();
                        taskDao.insert(task);
                    }
                    return 1;
                }catch (DuplicateKeyException e){
                    status.setRollbackOnly();
                    log.error("写入返利记录， 唯一索引冲突 userId: {}", userId, e);
                    throw new AppException(ResponseCode.INDEX_DUP.getCode(), e);
                }
            });
        }finally {
            dbRouter.clear();
        }

        // 异步发送mq消息
        for (BehaviorRebateAggregate behaviorRebateAggregate : behaviorRebateAggregates) {
            executor.execute(() -> {
                TaskEntity taskEntity = behaviorRebateAggregate.getTaskEntity();
                Task task = Task.builder()
                        .userId(taskEntity.getUserId())
                        .messageId(taskEntity.getMessageId())
                        .build();
                try{
                    // 发送消息
                    eventPublisher.publish(taskEntity.getTopic(), taskEntity.getMessage());
                    // 更新数据库记录，task任务表
                    taskDao.updateTaskSendMessageCompleted(task);
                }catch (Exception e){
                    log.error("写入返利记录，发送mq消息失败 userId:{} topicId:{}", userId, task.getTopic());
                    taskDao.updateTaskSendMessageFail(task);
                }
            });
        }
    }

    @Override
    public List<BehaviorRebateOrderEntity> queryOrderByOutBusinessNo(String userId, String outBusinessNo) {
        // 1. 请求对象
        UserBehaviorRebateOrder userBehaviorRebateOrder = UserBehaviorRebateOrder.builder()
                .userId(userId)
                .outBusinessNo(outBusinessNo)
                .build();
        List<UserBehaviorRebateOrder> userBehaviorRebateOrderList = userBehaviorRebateOrderDao.queryOrderByOutBusinessNo(userBehaviorRebateOrder);

        List<BehaviorRebateOrderEntity> behaviorRebateOrderEntities = new ArrayList<>();
        for (UserBehaviorRebateOrder behaviorRebateOrder : userBehaviorRebateOrderList) {
            BehaviorRebateOrderEntity behaviorRebateOrderEntity = BehaviorRebateOrderEntity.builder()
                        .userId(behaviorRebateOrder.getUserId())
                        .orderId(behaviorRebateOrder.getOrderId())
                        .behaviorType(behaviorRebateOrder.getBehaviorType())
                        .rebateDesc(behaviorRebateOrder.getRebateDesc())
                        .rebateType(behaviorRebateOrder.getRebateType())
                        .rebateConfig(behaviorRebateOrder.getRebateConfig())
                        .outBusinessNo(behaviorRebateOrder.getOutBusinessNo())
                        .bizId(behaviorRebateOrder.getBizId())
                        .build();
            behaviorRebateOrderEntities.add(behaviorRebateOrderEntity);
        }
        return behaviorRebateOrderEntities;
    }
}
