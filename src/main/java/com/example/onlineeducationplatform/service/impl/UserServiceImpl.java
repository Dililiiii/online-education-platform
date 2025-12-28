package com.example.onlineeducationplatform.service.impl;

import com.example.onlineeducationplatform.mapper.UserMapper;
import com.example.onlineeducationplatform.model.User;
import com.example.onlineeducationplatform.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    // 登录逻辑
    @Override
    public User login(String username, String password) {
        User user = userMapper.selectUserByUsername(username);
        // 用户名不存在/密码错误
        if (user == null || !user.getPassword().equals(password)) {
            return null;
        }
        return user;
    }

    // 注册逻辑
    @Override
    public String register(User user) {
        // 1. 检查用户名是否存在
        int count = userMapper.countUsername(user.getUsername());
        if (count > 0) {
            return "用户名已存在";
        }
        // 2. 默认注册为学生（仅管理员可注册教师/管理员）
        if (user.getRole() == null || !user.getRole().equals("student")) {
            user.setRole("student");
        }
        // 3. 插入用户
        int result = userMapper.insertUser(user);
        return result > 0 ? "注册成功" : "注册失败";
    }

    // 权限校验：仅教师/管理员可操作CRUD
    private boolean checkPermission(String operatorRole) {
        return "teacher".equals(operatorRole) || "admin".equals(operatorRole);
    }

    // 新增用户（带权限）
    @Override
    public String addUser(User user, String operatorRole) {
        if (!checkPermission(operatorRole)) {
            return "无权限：仅教师/管理员可新增用户";
        }
        int count = userMapper.countUsername(user.getUsername());
        if (count > 0) {
            return "用户名已存在";
        }
        int result = userMapper.insertUser(user);
        return result > 0 ? "新增成功" : "新增失败";
    }

    // 更新用户（带权限）
    @Override
    public String updateUser(User user, String operatorRole) {
        if (!checkPermission(operatorRole)) {
            return "无权限：仅教师/管理员可更新用户";
        }
        int result = userMapper.updateUser(user);
        return result > 0 ? "更新成功" : "更新失败";
    }

    // 删除用户（带权限）
    @Override
    public String deleteUser(Integer id, String operatorRole) {
        if (!checkPermission(operatorRole)) {
            return "无权限：仅教师/管理员可删除用户";
        }
        int result = userMapper.deleteUser(id);
        return result > 0 ? "删除成功" : "删除失败";
    }

    // 根据ID查询
    @Override
    public User getUserById(Integer id) {
        return userMapper.selectUserById(id);
    }

    // 按角色查询
    @Override
    public List<User> getUsersByRole(String role) {
        return userMapper.selectUsersByRole(role);
    }
}