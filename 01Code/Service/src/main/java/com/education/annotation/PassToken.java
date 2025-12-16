package com.education.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 标记不需要Token验证的方法/类
 */
@Target({ElementType.METHOD, ElementType.TYPE}) // 可用于方法或类上
@Retention(RetentionPolicy.RUNTIME) // 运行时保留
public @interface PassToken {
    boolean required() default true; // 默认需要检查
}
