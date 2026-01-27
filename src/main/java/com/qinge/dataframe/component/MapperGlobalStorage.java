package com.qinge.dataframe.component;


import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @Data: 2026/1/25 20:42
 * @Author: rnncnnc
 * @Description: 全局映射存储类
 */

public class MapperGlobalStorage {
    // 用ConcurrentHashMap保证线程安全（多线程读写时）
    // 静态Map（全局唯一，所有线程共享）
    private static final Map<String, Object> GLOBAL_MAP = new ConcurrentHashMap<>();

    // 私有构造器，避免实例化
    private MapperGlobalStorage() {}

    // 存入数据
    public static void set(String key, Object value) {
        GLOBAL_MAP.put(key, value);
    }

    // 获取数据
    public static <T> T get(String key, Class<T> clazz) {
        return clazz.cast(GLOBAL_MAP.get(key));
    }

    // 删除数据
    public static void remove(String key) {
        GLOBAL_MAP.remove(key);
    }
}
