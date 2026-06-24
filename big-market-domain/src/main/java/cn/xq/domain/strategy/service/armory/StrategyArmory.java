package cn.xq.domain.strategy.service.armory;

import cn.xq.domain.strategy.model.entity.StrategyAwardEntity;
import cn.xq.domain.strategy.repository.IStrategyRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/**
 * @description: 策略装配工厂
 */
@Slf4j
@Service
public class StrategyArmory implements IStrategyArmory {

    @Resource
    private IStrategyRepository repository;

    @Override
    public void assembleLotteryStrategy(Long strategyId) {
        // 1.查询策略配置
        List<StrategyAwardEntity> strategyAwardEntities = repository.queryStrategyAwardList(strategyId);
        log.info("策略ID：{} - 策略奖品列表：{}", strategyId, strategyAwardEntities);

        // 2.获取最小概率值
        BigDecimal minAwardRate = strategyAwardEntities.stream()
                .map(StrategyAwardEntity::getAwardRate)
                .min(BigDecimal::compareTo)
                .orElse(BigDecimal.ZERO);//orElse是默认值
        log.info("策略ID：{} - 最小概率值：{}", strategyId, minAwardRate);
        // 3.获取概率值总和
        BigDecimal totalAwardRate = strategyAwardEntities.stream()
                .map(StrategyAwardEntity::getAwardRate)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        log.info("策略ID：{} - 概率值总和：{}", strategyId, totalAwardRate);

        // 4.用 1 % 0.0001获取概率范围，百分位，千分位，万分位
        BigDecimal rateRange = totalAwardRate.divide(minAwardRate, 0, RoundingMode.CEILING);//向上取整

        log.info("策略ID：{} - 概率范围：{}", strategyId, rateRange);

        ArrayList<Integer> strategyAwardSearchRateTables = new ArrayList<>(rateRange.intValue());

        // 5.生成策略
        for (StrategyAwardEntity strategyAwardEntity : strategyAwardEntities) {
            Integer awardId = strategyAwardEntity.getAwardId();
            BigDecimal awardRate = strategyAwardEntity.getAwardRate();

            // 计算每个概率值按最小概率单位需要存放到查找表的数量
            int awardRateRange = awardRate.divide(minAwardRate, 0, RoundingMode.CEILING).intValue();
            for (int i = 0; i < awardRateRange; i++) {
                strategyAwardSearchRateTables.add(awardId);
            }
        }
        log.info("策略ID：{} - 策略查找表长度：{}", strategyId, strategyAwardSearchRateTables.size());

        // 6.将集合乱序掉
        Collections.shuffle(strategyAwardSearchRateTables);

        // 7.转换成集合
        HashMap<Integer, Integer> shufflestrategyAwardSearchRateTables = new HashMap<>();
        for (int i = 0; i < strategyAwardSearchRateTables.size(); i++) {
            shufflestrategyAwardSearchRateTables.put(i, strategyAwardSearchRateTables.get(i));
        }

        // 8.存储到Redis里
        repository.storeStrategyAwardSearchRateTables(strategyId, BigDecimal.valueOf(shufflestrategyAwardSearchRateTables.size()), shufflestrategyAwardSearchRateTables);
    }

    @Override
    public Integer getRandomAwardId(Long strategyId) {
        // 得到概率范围
        int rateRange = repository.getRateRange(strategyId);
        // 根据范围随机生成值
        return repository.getStrategyAwardAssemble(strategyId, new SecureRandom().nextInt(rateRange));
    }
}
