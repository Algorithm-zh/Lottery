package cn.xq.trigger.listener;

import cn.xq.domain.activity.model.entity.DeliveryOrderEntity;
import cn.xq.domain.activity.service.IRaffleActivityAccountQuotaService;
import cn.xq.domain.credit.model.event.CreditAdjustSuccessMessageEvent;
import cn.xq.types.enums.ResponseCode;
import cn.xq.types.event.BaseEvent;
import cn.xq.types.exception.AppException;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.TypeReference;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * @description: TODO
 */
@Slf4j
@Component
public class CreditAdjustSuccessCustomer {


    @Value("${spring.rabbitmq.topic.credit_adjust_success}")
    private String topic;

    @Resource
    private IRaffleActivityAccountQuotaService raffleActivityAccountQuotaService;

    @RabbitListener(queuesToDeclare = @Queue(value = "${spring.rabbitmq.topic.credit_adjust_success}"))
    public void listener(String message){
        try{
            log.info("监听积分账户调整成功消息, 进行交易商品发货 topic:{} message:{}", topic, message);
            BaseEvent.EventMessage<CreditAdjustSuccessMessageEvent.CreditAdjustSuccessMessage> eventMessage = JSON.parseObject(message, new TypeReference<BaseEvent.EventMessage<CreditAdjustSuccessMessageEvent.CreditAdjustSuccessMessage>>() {
            }.getType());
            CreditAdjustSuccessMessageEvent.CreditAdjustSuccessMessage creditAdjustSuccessMessage = eventMessage.getData();
            // 积分发货
            DeliveryOrderEntity deliveryOrderEntity = DeliveryOrderEntity.builder()
                    .userId(creditAdjustSuccessMessage.getUserId())
                    .outBusinessNo(creditAdjustSuccessMessage.getOutBusinessNo())
                    .build();
            raffleActivityAccountQuotaService.updateOrder(deliveryOrderEntity);
        }catch (AppException e){
            if(ResponseCode.INDEX_DUP.getCode().equals(e.getCode())){
                log.warn("监听积分账户调整成功消息, 进行交易商品发货, 消息重复 topic:{} message:{}", topic, message);
                return;
            }
            throw e;
        }catch (Exception e){
            log.error("监听积分账户调整成功消息, 进行交易商品发货, 消息消费失败 topic:{} message:{}", topic, message);
            throw e;
        }
    }
}
