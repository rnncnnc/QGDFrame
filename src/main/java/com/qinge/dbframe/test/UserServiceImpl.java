package com.qinge.dbframe.test;


import com.qinge.dbframe.mapper.UserMapper;
import com.qinge.dbframe.query.Query;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Data: 2026/1/27 15:27
 * @Author: rnncnnc
 * @Description:
 */

@Service
public class UserServiceImpl implements UserService {

    @Resource
    private UserMapper userMapper;

    @Override
    public List<UserEntity> selectList(Query<UserEntity> query) {
        return userMapper.select(query);
    }

    @Override
    public UserEntity selectAt(Query<UserEntity> query) {
        return userMapper.selectOne(query);
    }

    @Override
    public void insert(UserEntity entity) {
        userMapper.insert(entity);
    }

    @Override
    public void insertBatch(List<UserEntity> entityList) {
        userMapper.insertBatch(entityList);
    }

    @Override
    public void update(Query<UserEntity> query, UserEntity entity) {
        userMapper.update(query, entity);
    }

     /**
      * 删除数据
      * @param query
      */
    @Override
    public void delete(Query<UserEntity> query) {
        userMapper.delete(query);
    }
}
