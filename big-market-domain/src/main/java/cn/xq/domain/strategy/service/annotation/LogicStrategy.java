package cn.xq.domain.strategy.service.annotation;

import cn.xq.domain.strategy.service.rule.filter.factory.DefaultLogicFactory;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @description: 策略自定义枚举
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface LogicStrategy {

    cn.xq.domain.strategy.service.rule.filter.factory.DefaultLogicFactory.LogicModel logicMode();
}
