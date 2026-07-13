package com.intership.dao;

import com.intership.pojo.entity.Admin;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface IAdminDao
{
    //管理员登录
    Admin login(@Param("username") String username, @Param("password") String password);

    //管理员注册
    Admin getById(@Param("id") Long id);
}
