package cn.xq.domain.award.service;

import cn.xq.domain.award.event.SendAwardMessageEvent;
import cn.xq.domain.award.model.aggregate.UserAwardRecordAggregate;
import cn.xq.domain.award.model.entity.DistributeAwardEntity;
import cn.xq.domain.award.model.entity.TaskEntity;
import cn.xq.domain.award.model.entity.UserAwardRecordEntity;
import cn.xq.domain.award.model.vo.TaskStateVO;
import cn.xq.domain.award.repository.IAwardRepository;
import cn.xq.domain.award.service.distribute.IDistributeAward;
import cn.xq.types.event.BaseEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Map;

/**
 * @description: TODO
 */
@Slf4j
@Service
public class AwardService implements IAwardService{

    private IAwardRepository awardRepository;

    private SendAwardMessageEvent sendAwardMessageEvent;

    // key 是bean的名称，value则是具体的服务
    private final Map<String, IDistributeAward> distributeAwardMap;

    public AwardService(Map<String, IDistributeAward> distributeAwardMap, SendAwardMessageEvent sendAwardMessageEvent, IAwardRepository awardRepository) {
        this.distributeAwardMap = distributeAwardMap;
        this.sendAwardMessageEvent = sendAwardMessageEvent;
        this.awardRepository = awardRepository;
    }


    @Override
    public void saveUserAwardRecord(UserAwardRecordEntity userAwardRecordEntity) {
        // 构建消息对象
        SendAwardMessageEvent.SendAwardMessage sendAwardMessage = SendAwardMessageEvent.SendAwardMessage.builder()
                .userId(userAwardRecordEntity.getUserId())
                .orderId(userAwardRecordEntity.getOrderId())
                .awardId(userAwardRecordEntity.getAwardId())
                .awardTitle(userAwardRecordEntity.getAwardTitle())
                .awardConfig(userAwardRecordEntity.getAwardConfig())
                .build();

        BaseEvent.EventMessage<SendAwardMessageEvent.SendAwardMessage> sendAwardMessageEventMessage = sendAwardMessageEvent.buildEventMessage(sendAwardMessage);

        // 构建任务对象
        TaskEntity taskEntity = TaskEntity.builder()
                .userId(userAwardRecordEntity.getUserId())
                .topic(sendAwardMessageEvent.topic())
                .messageId(sendAwardMessageEventMessage.getId())
                .message(sendAwardMessageEventMessage)
                .state(TaskStateVO.create)
                .build();

        // 构建聚合对象
        UserAwardRecordAggregate userAwardRecordAggregate = UserAwardRecordAggregate.builder()
                .taskEntity(taskEntity)
                .userAwardRecordEntity(userAwardRecordEntity)
                .build();

        awardRepository.saveUserAwardRecord(userAwardRecordAggregate);

    }

    @Override
    public void distributeAward(DistributeAwardEntity distributeAwardEntity) {
        // 奖品key
        String awardKey = awardRepository.queryAwardKey(distributeAwardEntity.getAwardId());
        if(null == awardKey){
            log.error("分发奖品，奖品id不存在, awardKey:{}", awardKey);
            return ;
        }

        // 巧妙的利用了spring 的bean的map注入机制,将服务的bean的名字和awardKey设置为一样的，然后通过awardKey获取对应的服务, 这样就不需要写if else
        IDistributeAward distributeAward = distributeAwardMap.get(awardKey);
        if(null == distributeAward){
            log.error("分发奖品，对应的服务不存在, awardKey:{}", awardKey);
            //todo 后续完善全部奖品后需要加入异常
            //throw new RuntimeException("分发奖品，奖品" + awardKey + "对应的服务不存在");
            return;
        }

        // 发放奖品
        distributeAward.giveOutPrizes(distributeAwardEntity);
    }
}
