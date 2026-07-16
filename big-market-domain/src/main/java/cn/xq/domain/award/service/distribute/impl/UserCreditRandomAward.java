package cn.xq.domain.award.service.distribute.impl;

import cn.xq.domain.award.model.aggregate.GiveOutPrizesAggregate;
import cn.xq.domain.award.model.entity.DistributeAwardEntity;
import cn.xq.domain.award.model.entity.UserAwardRecordEntity;
import cn.xq.domain.award.model.entity.UserCreditAwardEntity;
import cn.xq.domain.award.model.vo.AwardStateVO;
import cn.xq.domain.award.repository.IAwardRepository;
import cn.xq.domain.award.service.distribute.IDistributeAward;
import cn.xq.types.common.Constants;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.MathContext;

/**
 * @description: 用户积分奖品，支持award_config透传， 满足黑名单积分奖励
 */
@Component("user_credit_random")
public class UserCreditRandomAward implements IDistributeAward {

    @Resource
    private IAwardRepository awardRepository;

    @Override
    public void giveOutPrizes(DistributeAwardEntity distributeAwardEntity) {
        Integer awardId = distributeAwardEntity.getAwardId();
        String awardConfig = distributeAwardEntity.getAwardConfig();

        if(StringUtils.isBlank(awardConfig)){
            awardConfig = awardRepository.queryAwardConfig(awardId);
        }

        //1,100 是一个范围, 抽到这个范围下的积分值
        String[] creditRange = awardConfig.split(Constants.SPLIT);
        if(creditRange.length != 2){
            throw new RuntimeException("award_config [" + awardConfig + "] 配置不是一个范围值");
        }

        // 生成随机积分值 就是奖励
        BigDecimal creditAmount = generateRandom(new BigDecimal(creditRange[0]), new BigDecimal(creditRange[1]));

        // 构建聚合对象 - 用户发奖记录
        UserAwardRecordEntity userAwardRecordEntity = GiveOutPrizesAggregate.buildDistributeUserAwardRecordEntity(
                distributeAwardEntity.getUserId(),
                distributeAwardEntity.getOrderId(),
                distributeAwardEntity.getAwardId(),
                AwardStateVO.complete
        );
        // 构建聚合对象 - 用户积分奖品
        UserCreditAwardEntity userCreditAwardEntity = GiveOutPrizesAggregate.buildUserCreditAwardEntity(
                distributeAwardEntity.getUserId(),
                creditAmount
        );
        GiveOutPrizesAggregate giveOutPrizesAggregate = GiveOutPrizesAggregate.builder()
                .userId(distributeAwardEntity.getUserId())
                .userCreditAwardEntity(userCreditAwardEntity)
                .userAwardRecordEntity(userAwardRecordEntity)
                .build();

        // 存储发奖对象
        awardRepository.saveGiveOutPrizesAggregate(giveOutPrizesAggregate);
    }

    private BigDecimal generateRandom(BigDecimal min, BigDecimal max){
        if(min.equals(max)) return min;
        BigDecimal randomBigDecimal = min.add(BigDecimal.valueOf(Math.random()).multiply(max.subtract(min)));
        return randomBigDecimal.round(new MathContext(12));
    }
}
