package com.qinge.dbframe.test;


import com.qinge.dbframe.query.Query;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Data: 2026/1/27 15:27
 * @Author: rnncnnc
 * @Description:
 */

@RestController
@RequestMapping("/user")
public class UserController {

    @Resource
    private UserService userService;

    @RequestMapping("/selectAll")
    public List<UserEntity> selectAll() {
        return userService.selectList(new Query<>(UserEntity.class));
    }

    @RequestMapping("/select")
    public List<UserEntity> select(String name) {
        Query<UserEntity> userEntityQuery = Query.of(UserEntity.class)
                .eq(UserEntity::getName, name);
        return userService.selectList(userEntityQuery);
    }

    @RequestMapping("/selectOne")
    public UserEntity selectOne() {
        return userService.selectAt(new Query<>(UserEntity.class));
    }

    @PostMapping("/insert")
    public void insert(@RequestBody UserEntity userEntity) {
        userService.insert(userEntity);
    }

     @PostMapping("/insertBatch")
    public void insertBatch(@RequestBody List<UserEntity> userEntityList) {
        // UserEntity saber = new UserEntity();
        // saber.setName("saber");
        // saber.setAge(21);
        // saber.setDescription("亚瑟王");
        //
        //
        // UserEntity lancer = new UserEntity();
        // lancer.setName("lancer");
        // lancer.setAge(22);
        // lancer.setDescription("枪兵");
        //
        // UserEntity basker = new UserEntity();
        // basker.setName("basker");
        // basker.setAge(23);
        // basker.setDescription("破坏者");

        userService.insertBatch(userEntityList);
    }

    @PutMapping("/update")
    public void update(String name, @RequestBody UserEntity userEntity) {
        Query<UserEntity> query = Query.of(UserEntity.class)
                .eq(UserEntity::getName, name);
        userService.update(query, userEntity);
    }

     /**
      * 删除数据
      * @param name
      */
    @DeleteMapping("/delete")
    public void delete(String name) {
        Query<UserEntity> query = Query.of(UserEntity.class)
                .eq(UserEntity::getName, name);
        userService.delete(query);
    }
}
