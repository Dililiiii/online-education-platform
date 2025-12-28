package com.example.onlineeducationplatform.service;

import com.example.onlineeducationplatform.model.User;
import java.util.List;

public interface UserService {
    // 登录
    User login(String username, String password);

    // 注册
    String register(User user);

    // 基础CRUD（带权限）
    User getUserById(Integer id);
    String addUser(User user, String operatorRole); // operatorRole：操作人角色
    String updateUser(User user, String operatorRole);
    String deleteUser(Integer id, String operatorRole);

    // 按角色查询
    List<User> getUsersByRole(String role);
}