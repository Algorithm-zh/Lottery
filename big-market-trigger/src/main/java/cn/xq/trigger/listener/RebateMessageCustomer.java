package cn.xq.trigger.listener;

import cn.xq.domain.activity.model.entity.SkuRechargeEntity;
import cn.xq.domain.activity.service.IRaffleActivityAccountQuotaService;
import cn.xq.domain.rebate.event.SendRebateMessageEvent;
import cn.xq.domain.rebate.model.vo.RebateTypeVO;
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
 * @description: 监听：返利消息消费
 */
@Slf4j
@Component
public class RebateMessageCustomer {


    @Value("${spring.rabbitmq.topic.send_rebate}")
    private String topic;

    @Resource
    private IRaffleActivityAccountQuotaService raffleActivityAccountQuotaService;

    @RabbitListener(queuesToDeclare = @Queue(value = "${spring.rabbitmq.topic.send_rebate}"))
    public void listener(String message){
        try{
            log.info("监听用户行为返利消息 topic:{} message:{}", topic, message);
            // 1. 转换消息
            BaseEvent.EventMessage<SendRebateMessageEvent.RebateMessage> eventMessage = JSON.parseObject(message, new TypeReference<BaseEvent.EventMessage<SendRebateMessageEvent.RebateMessage>>() {
            }.getType());

            SendRebateMessageEvent.RebateMessage rebateMessage = eventMessage.getData();
            if(!RebateTypeVO.SKU.getCode().equals(rebateMessage.getRebateType())){
                log.info("监听用户行为返利消息 - 非sku奖励暂时不处理 topic:{} message:{}", topic, message);
                return;
            }

            // 2. 入账奖励
            SkuRechargeEntity skuRechargeEntity = SkuRechargeEntity.builder()
                    .userId(rebateMessage.getUserId())
                    .sku(Long.valueOf(rebateMessage.getRebateConfig()))
                    .outBusinessNo(rebateMessage.getBizId())
                    .build();
            raffleActivityAccountQuotaService.createOrder(skuRechargeEntity);

            log.info("监听用户行为返利消息 入账成功 topic:{} message:{}", topic, message);
        }catch (Exception e){
            log.error("监听用户行为返利消息，消费失败 topic:{} message:{}", topic, message, e);
            throw e;
        }
    }

}
