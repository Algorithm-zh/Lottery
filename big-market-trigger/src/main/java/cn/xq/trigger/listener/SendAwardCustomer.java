package cn.xq.trigger.listener;

import cn.xq.domain.award.event.SendAwardMessageEvent;
import cn.xq.domain.award.model.entity.DistributeAwardEntity;
import cn.xq.domain.award.service.IAwardService;
import cn.xq.domain.award.service.distribute.IDistributeAward;
import cn.xq.types.event.BaseEvent;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * @description: 用户奖品记录消息消费者
 */
@Slf4j
@Component
public class SendAwardCustomer {

    @Value("${spring.rabbitmq.topic.send_award}")
    private String topic;

    @Resource
    private IAwardService awardService;

    @RabbitListener(queuesToDeclare = @Queue(value = "${spring.rabbitmq.topic.send_award}"))
    public void listener(String message){
        try{
            log.info("监听用户奖品发送消息 topic:{} message:{}", topic, message);

            BaseEvent.EventMessage<SendAwardMessageEvent.SendAwardMessage> eventMessage = JSON.parseObject(message, new TypeReference<BaseEvent.EventMessage<SendAwardMessageEvent.SendAwardMessage>>() {
            }.getType());
            SendAwardMessageEvent.SendAwardMessage sendAwardMessage = eventMessage.getData();

            DistributeAwardEntity distributeAwardEntity = DistributeAwardEntity.builder()
                    .userId(sendAwardMessage.getUserId())
                    .awardId(sendAwardMessage.getAwardId())
                    .awardConfig(sendAwardMessage.getAwardConfig())
                    .orderId(sendAwardMessage.getOrderId())
                    .build();

            awardService.distributeAward(distributeAwardEntity);

            log.info("监听用户奖品发送消息 消费完成 topic:{} message:{}", topic, message);

        }catch (Exception e){
            log.error("监听用户奖品发送消息失败 topic:{} message:{}", topic, message);
            throw e;
        }
    }

}
