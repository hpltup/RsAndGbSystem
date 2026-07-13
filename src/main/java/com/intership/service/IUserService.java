package com.intership.service;

import com.intership.pojo.entity.User;
import com.intership.pojo.vo.ResultVo;

import java.util.List;

public interface IUserService
{
    //用户列表 + 查询
    List<User> allUser(String studentId, String username);

    //禁用用户
    void banUser(String userId, Integer status);

    // 用户登录
    ResultVo login(String studentId, String password);

    ResultVo registry(User user);

    ResultVo getById(String id);

    ResultVo update(User user);

    //用户支付拼车单
    ResultVo payCarpool(String carNo, String userId);

    //用户支付拼团单
    ResultVo payGroupBuy(String groupNo, String userId);

    //管理员分页查询用户
    ResultVo userByPage(int start, int size);
}
