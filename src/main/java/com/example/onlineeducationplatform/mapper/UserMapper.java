package com.example.onlineeducationplatform.mapper;

import com.example.onlineeducationplatform.model.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserMapper {
    // 基础CRUD
    User selectUserById(Integer id);
    int insertUser(User user);
    int updateUser(User user);
    int deleteUser(Integer id);

    // 登录：根据用户名查询（含密码/角色）
    User selectUserByUsername(@Param("username") String username);

    // 注册：检查用户名是否存在
    int countUsername(@Param("username") String username);

    // 分页查询（按角色）
    List<User> selectUsersByRole(@Param("role") String role);
}