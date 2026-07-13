package com.intership.service;

import com.intership.pojo.entity.OrderInfo;
import com.intership.pojo.vo.ResultVo;

import java.util.List;

public interface IOrderInfoService
{
    //管理员查询所有订单
    List<OrderInfo> allAdminOrderInfo(String orderNo, String studentId, Integer payStatus);

    //用户获取所有已付款订单
    List<OrderInfo> allUserPayOrder(String studentId);

    //用户获取所有未付款订单
    List<OrderInfo> allUserUnPayOrder(String studentId);

    //管理员分页查询订单
    ResultVo orderByPage(int start, int size);
}
