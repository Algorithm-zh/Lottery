package cn.xq.domain.credit.model.aggregate;

import cn.xq.domain.award.model.vo.TaskStateVO;
import cn.xq.domain.credit.model.entity.CreditAccountEntity;
import cn.xq.domain.credit.model.entity.CreditOrderEntity;
import cn.xq.domain.credit.model.entity.TaskEntity;
import cn.xq.domain.credit.model.event.CreditAdjustSuccessMessageEvent;
import cn.xq.domain.credit.model.vo.TradeNameVO;
import cn.xq.domain.credit.model.vo.TradeTypeVO;
import cn.xq.types.event.BaseEvent;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.RandomStringUtils;

import java.math.BigDecimal;

/**
 * @description: TODO
 */

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TradeAggregate {

    private String userId;

    private CreditAccountEntity creditAccountEntity;

    private CreditOrderEntity creditOrderEntity;

    // 任务实体 - 补偿mq消息
    private TaskEntity taskEntity;

    public static CreditAccountEntity createCreditAccountEntity(String userId, BigDecimal adjustAmount){
        return CreditAccountEntity.builder()
                .userId(userId)
                .adjustAmount(adjustAmount)
                .build();
    }

    public static CreditOrderEntity createCreditOrderEntity(String userId, TradeNameVO tradeName, TradeTypeVO tradeType, BigDecimal tradeAmount, String outBusinessNo){
        return CreditOrderEntity.builder()
                .userId(userId)
                .orderId(RandomStringUtils.randomNumeric(12))
                .tradeName(tradeName)
                .tradeType(tradeType)
                .tradeAmount(tradeAmount)
                .outBusinessNo(outBusinessNo)
                .build();
    }

    public static TaskEntity createTaskEntity(String userId, String topic, String messageId, BaseEvent.EventMessage<CreditAdjustSuccessMessageEvent.CreditAdjustSuccessMessage> message){
        return TaskEntity.builder()
                .userId(userId)
                .topic(topic)
                .messageId(messageId)
                .message(message)
                .state(TaskStateVO.create)
                .build();
    }
}
