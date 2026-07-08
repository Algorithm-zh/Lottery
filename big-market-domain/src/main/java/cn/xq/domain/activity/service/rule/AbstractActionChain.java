package cn.xq.domain.activity.service.rule;

import cn.xq.domain.activity.model.entity.ActivityCountEntity;
import cn.xq.domain.activity.model.entity.ActivityEntity;
import cn.xq.domain.activity.model.entity.ActivitySkuEntity;

/**
 * @description: 下单规则责任链抽象类
 */
public abstract class AbstractActionChain implements IActionChain{

    private IActionChain next;

    @Override
    public IActionChain next() {
        return next;
    }

    @Override
    public IActionChain appendNext(IActionChain next) {
        this.next = next;
        return next;
    }
}
