package cn.xq.domain.rebate.service;

import cn.xq.domain.rebate.model.entity.BehaviorEntity;
import cn.xq.domain.rebate.model.entity.BehaviorRebateOrderEntity;

import java.util.List;

/**
 * @description: 行为返利服务接口
 */
public interface IBehaviorRebateService {

    /**
     * 创建行为动作的入账订单
     * @param behaviorEntity 行为实体对象
     * @return 订单ID
     */
    List<String> createOrder(BehaviorEntity behaviorEntity);

    /**
     * 根据外部单号查询订单
     * @param userId 用户id
     * @param outBusinessNo 外部单号
     * @return
     */
    List<BehaviorRebateOrderEntity> queryOrderByOutBusinessNo(String userId, String outBusinessNo);
}
