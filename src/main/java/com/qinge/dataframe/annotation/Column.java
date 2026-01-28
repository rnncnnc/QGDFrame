package com.qinge.dataframe.annotation;


import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @Data: 2026/1/28 19:46
 * @Author: rnncnnc
 * @Description: 列注解
 */

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Column {
    /**
     * 列名
     * @return
     */
    String value() default "";
}
