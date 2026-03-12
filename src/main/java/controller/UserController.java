package com.example.demo.controller;

import com.example.demo.entity.User;
import org.springframework.web.bind.annotation.*;

/**
 * 用户控制器（子包：com.example.demo.controller）
 * 接口路径：/api/users
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    // 1. 查询用户（GET）
    @GetMapping("/{id}")
    public String getUser(@PathVariable("id") Long id) {
        return "查询成功 → 用户ID：" + id;
    }

    // 2. 新增用户（POST）
    @PostMapping
    public String createUser(@RequestBody User user) {
        return "新增成功 → 用户名：" + user.getName() + "，年龄：" + user.getAge();
    }

    // 3. 更新用户（PUT）
    @PutMapping("/{id}")
    public String updateUser(@PathVariable("id") Long id, @RequestBody User user) {
        return "更新成功 → 用户ID：" + id + "，新名称：" + user.getName();
    }

    // 4. 删除用户（DELETE）
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable("id") Long id) {
        return "删除成功 → 用户ID：" + id;
    }
}