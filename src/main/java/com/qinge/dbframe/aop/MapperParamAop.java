package com.qinge.dbframe.aop;

import com.qinge.dbframe.component.MapperGlobalStorage;
import com.qinge.dbframe.constant.MapperStorage;
import com.qinge.dbframe.query.Query;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.lang.reflect.Parameter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Aspect
@Component
public class MapperParamAop {

    private Class<?> entityClass;

    @Around("execution(* com.qinge.dbframe.mapper..*.*(..))")
    public Object injectParam(ProceedingJoinPoint joinPoint) throws Throwable {
        // 1. 获取原参数、方法签名
        Object[] originalArgs = joinPoint.getArgs();
        MethodSignature methodSignature = (MethodSignature) joinPoint.getSignature();

        // 2. 无参数时，直接执行原方法（避免空指针）
        if (originalArgs == null || originalArgs.length == 0) {
            Object proceed = joinPoint.proceed();

            return proceed;
        }

        // 3. 核心逻辑：根据原参数类型，追加通用参数（不替换原参数）
        injectCommonParams(originalArgs, methodSignature.getMethod().getParameters());

        // 4. 执行原方法，传入**修改后的原参数数组**（而非新数组）
        Object proceed = joinPoint.proceed(originalArgs);
        if (proceed != null) {
            if (proceed instanceof Map<?,?>) {
                return convertMapToEntity((HashMap<String, Object>) proceed, entityClass);
            } else if (proceed instanceof List<?>) {
                // 检查列表元素是否为 HashMap
                if (!((List<?>) proceed).isEmpty() && ((List<?>) proceed).get(0) instanceof Map<?, ?>) {
                    return convertMapListToEntityList((List<HashMap<String, Object>>) proceed);
                }
            }
        }
        return proceed;
    }

    private <T> T convertMapToEntity(HashMap<String, Object> map, Class<T> entityClass) {
        try {
            T entity = entityClass.getDeclaredConstructor().newInstance();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String fieldName = entry.getKey();
                Object fieldValue = entry.getValue();

                Field field = entity.getClass().getDeclaredField(fieldName);
                field.setAccessible(true);
                field.set(entity, fieldValue);
            }
            return entity;
        } catch (Exception e) {
            throw new RuntimeException("Error converting map to entity", e);
        }
    }

    public <T> List<T> convertMapListToEntityList(List<HashMap<String, Object>> mapList) {
        return mapList.stream()
                .map(map -> convertMapToEntity(map, (Class<T>) entityClass))
                .toList();
    }


    /**
     * 核心工具方法：根据参数类型，追加通用参数（租户ID/用户ID等）
     * @param originalArgs 原参数数组
     * @param parameters 方法参数声明（含@Param注解）
     */
    private void injectCommonParams(Object[] originalArgs, Parameter[] parameters) {
        for (int i = 0; i < originalArgs.length; i++) {
            Object arg = originalArgs[i];
            Parameter param = parameters[i];

            if (arg != null && !param.getType().isPrimitive() && arg instanceof Query<?>) {
                try {
                    Class<?> entityClass = ((Query<?>) arg).getEntityClass();
                    this.entityClass = entityClass;

                    String tableName = MapperGlobalStorage.get(entityClass.getName() + MapperStorage.SEP + MapperStorage.TABLE_NAME, String.class);
                    String idColumn = MapperGlobalStorage.get(entityClass.getName() + MapperStorage.SEP + MapperStorage.ID_COLUMN, String.class);
                    HashMap<String, String> columnMap = MapperGlobalStorage.get(entityClass.getName() + MapperStorage.SEP + MapperStorage.COLUMN_MAP, HashMap.class);

                    // 给Query对象追加tenantId字段（需保证Query类有对应的setter/字段）
                    setFieldValue(arg, "tableName", tableName);
                    setFieldValue(arg, "idColumn", idColumn);
                    setFieldValue(arg, "columnMap", columnMap);
                } catch (Exception e) {
                    // 若Query类无对应字段，可忽略或抛异常（根据业务需求）
                    // 也可封装为Map，结合@Param注解传递（见场景3）
                    System.err.println("Query类无tenantId/currentUserId字段，跳过注入：" + e.getMessage());
                }
            } else if (arg != null && !param.getType().isPrimitive() && !(arg instanceof List<?>)) {
                HashMap<String, Object> map = new HashMap<>();
                HashMap<String, String> columnMap = MapperGlobalStorage.get(arg.getClass().getName() + MapperStorage.SEP + MapperStorage.COLUMN_MAP, HashMap.class);
                HashMap<String, Object> kvMap = new HashMap<>();
                Field[] fields = arg.getClass().getDeclaredFields();
                for (Field field : fields) {
                    field.setAccessible(true);

                    try {
                        String fieldName = field.getName();
                        Object value = field.get(arg);
                        if (columnMap.containsKey(fieldName) && value != null) {
                            kvMap.put(columnMap.get(fieldName), value);
                        }
                    } catch (IllegalAccessException e) {
                        throw new RuntimeException(e);
                    }
                }

                String tableName = MapperGlobalStorage.get(arg.getClass().getName() + MapperStorage.SEP + MapperStorage.TABLE_NAME, String.class);
                String idColumn = MapperGlobalStorage.get(arg.getClass().getName() + MapperStorage.SEP + MapperStorage.ID_COLUMN, String.class);

                map.put("kvMap", kvMap);
                map.put("tableName", tableName);
                map.put("idColumn", idColumn);
                map.put("columnMap", columnMap);
                originalArgs[i] = map;
            } else if (arg != null && !param.getType().isPrimitive() && arg instanceof List<?>) {
                List<?> list = (List<?>) arg;
                if (!list.isEmpty()) {
                    HashMap<String, Object> map = new HashMap<>();
                    HashMap<String, String> columnMap = MapperGlobalStorage.get(list.get(0).getClass().getName() + MapperStorage.SEP + MapperStorage.COLUMN_MAP, HashMap.class);
                    List<HashMap<String, Object>> mapList = new ArrayList<>();
                    for (Object obj : list) {
                        HashMap<String, Object> kvMap = new HashMap<>();
                        Field[] fields = obj.getClass().getDeclaredFields();
                        for (Field field : fields) {
                            field.setAccessible(true);

                            try {
                                String fieldName = field.getName();
                                Object value = field.get(obj);
                                if (columnMap.containsKey(fieldName) && value != null) {
                                    kvMap.put(columnMap.get(fieldName), value);
                                }
                            } catch (IllegalAccessException e) {
                                throw new RuntimeException(e);
                            }
                        }
                        mapList.add(kvMap);
                    }

                    String tableName = MapperGlobalStorage.get(list.get(0).getClass().getName() + MapperStorage.SEP + MapperStorage.TABLE_NAME, String.class);
                    String idColumn = MapperGlobalStorage.get(list.get(0).getClass().getName() + MapperStorage.SEP + MapperStorage.ID_COLUMN, String.class);

                    map.put("kvMapList", mapList);
                    map.put("tableName", tableName);
                    map.put("idColumn", idColumn);
                    map.put("columnMap", columnMap);
                    originalArgs[i] = map;
                }
            }




        }
    }

    /**
     * 反射给对象设置字段值（支持私有字段）
     */
    private void setFieldValue(Object obj, String fieldName, Object value) throws IllegalAccessException {
        Field field = ReflectionUtils.findField(obj.getClass(), fieldName);
        if (field != null) {
            field.setAccessible(true); // 突破私有字段访问限制
            field.set(obj, value);
        }
    }
}