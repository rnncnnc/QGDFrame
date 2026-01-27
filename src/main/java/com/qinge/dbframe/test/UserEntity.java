package com.qinge.dbframe.test;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * @Data: 2026/1/27 15:27
 * @Author: rnncnnc
 * @Description:
 */

@Entity
@Table(name = "t_user")
public class UserEntity  {


    /**
     * @Description: id
     */
    @Column(name = "id")
    @Id
    private Integer id;


    /**
     * @Description: 名字  名字
     */
    @Column(name = "name")
    private String name;


    /**
     * @Description: 年龄
     */
    @Column(name = "age")
    private Integer age;


    /**
     * @Description:
     */
    @Column(name = "description")
    private String description;


    public UserEntity() {
    }

    public UserEntity(Integer id, String name, Integer age, String description) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.description = description;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return this.id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Integer getAge() {
        return this.age;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return this.description;
    }
}
