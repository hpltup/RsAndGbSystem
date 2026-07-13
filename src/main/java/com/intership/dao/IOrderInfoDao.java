package com.intership.dao;

import com.intership.pojo.entity.OrderInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface IOrderInfoDao
{
    //管理员查询所有订单
    List<OrderInfo> allAdminOrderInfo(@Param("orderNo") String orderNo, @Param("studentId") String studentId, @Param("payStatus") Integer payStatus);

    //用户获取所有已付款订单
    List<OrderInfo> allUserPayOrder(String studentId);

    //用户获取所有未付款订单
    List<OrderInfo> allUserUnPayOrder(@Param("studentId") String studentId);

    //用户拼车或拼团成功
    void insertOrderInfo(OrderInfo orderInfo);

    //用户支付拼车单
    void payCarpool(@Param("carNo") String carNo, @Param("studentId") String studentId);

    //用户支付拼团单
    void payGroupBuy(@Param("groupNo") String groupNo, @Param("studentId") String studentId);

    //管理员订单总数
    int adminCountOrder();

    //订单分页展示
    List<OrderInfo> orderInfoPage(@Param("start") int start, @Param("size") int size);
}
