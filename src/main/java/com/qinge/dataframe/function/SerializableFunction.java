package com.qinge.dataframe.function;


import java.io.Serializable;
import java.util.function.Function;

/**
 * @Data: 2026/1/25 18:34
 * @Author: rnncnnc
 * @Description:
 */

@FunctionalInterface
public interface SerializableFunction<T, R> extends Function<T, R>, Serializable {
}
