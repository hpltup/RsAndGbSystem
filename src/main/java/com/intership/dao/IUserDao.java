package com.intership.dao;

import com.intership.pojo.entity.OrderInfo;
import com.intership.pojo.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface IUserDao
{
    //用户列表 + 搜索
    List<User> allUser(@Param("studentId") String studentId, @Param("username") String username);

    //禁用用户
    void banUser(@Param("userId") String userId, @Param("status") Integer status);

    // 用户登录
    User login(@Param("studentId") String studentId);

    // 用户注册
    void register(User user);

    // 学号是否存在
    Integer existsByStudentId(@Param("studentId") String studentId);

    // 根据ID查询用户
    User getById(@Param("id") String id);

    //编辑用户信息
    void updateUserInfo(User user);

    //所有用户数量
    int allUserCount();

    //分页查询
    List<User> allUserByPage(@Param("start") int start, @Param("size") int size);

}
