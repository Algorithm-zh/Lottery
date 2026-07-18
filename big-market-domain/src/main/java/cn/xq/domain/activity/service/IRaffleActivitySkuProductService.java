package cn.xq.domain.activity.service;

import cn.xq.domain.activity.model.entity.SkuProductEntity;

import java.util.List;

/**
 * @description: TODO
 */
public interface IRaffleActivitySkuProductService {

    List<SkuProductEntity> querySkuProductEntityListByActivityId(Long activityId);
}
