package com.example.demo.entity;

/**
 * 用户实体类（子包：com.example.demo.entity）
 */
public class User {
    private String name;
    private Long id;
    private Integer age;

    // 无参构造（Spring接收JSON必须）
    public User() {}

    // 全参构造
    public User(String name, Long id, Integer age) {
        this.name = name;
        this.id = id;
        this.age = age;
    }

    // Getter/Setter方法（Spring解析JSON必须）
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}