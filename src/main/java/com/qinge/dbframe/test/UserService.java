package com.qinge.dbframe.test;

import com.qinge.dbframe.query.Query;

import java.util.List;

/**
 * @Data: 2026/1/27 15:27
 * @Author: rnncnnc
 * @Description:
 */

public interface UserService {

    List<UserEntity> selectList(Query<UserEntity> query);

    UserEntity selectAt(Query<UserEntity> query);

    void insert(UserEntity entity);

    void insertBatch(List<UserEntity> entityList);

    void update(Query<UserEntity> query, UserEntity entity);

     /**
      * 删除数据
      * @param query
      */
    void delete(Query<UserEntity> query);
}
