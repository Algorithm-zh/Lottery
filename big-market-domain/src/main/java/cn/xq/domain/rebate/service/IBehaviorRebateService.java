package cn.xq.domain.rebate.service;

import cn.xq.domain.rebate.model.entity.BehaviorEntity;

import java.util.List;

/**
 * @description: 行为返利服务接口
 */
public interface IBehaviorRebateService {

    List<String> createOrder(BehaviorEntity behaviorEntity);
}
