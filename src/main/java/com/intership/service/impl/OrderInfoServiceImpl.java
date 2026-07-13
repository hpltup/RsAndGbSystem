package com.intership.service.impl;

import com.intership.dao.IOrderInfoDao;
import com.intership.pojo.entity.OrderInfo;
import com.intership.pojo.entity.User;
import com.intership.pojo.vo.ResultVo;
import com.intership.service.IOrderInfoService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class OrderInfoServiceImpl implements IOrderInfoService
{
    @Resource
    private IOrderInfoDao orderInfoDao;

    @Override
    public List<OrderInfo> allAdminOrderInfo(String orderNo, String studentId, Integer payStatus)
    {
        return orderInfoDao.allAdminOrderInfo(orderNo, studentId, payStatus);
    }

    @Override
    public List<OrderInfo> allUserPayOrder(String studentId)
    {
        return orderInfoDao.allUserPayOrder(studentId);
    }

    @Override
    public List<OrderInfo> allUserUnPayOrder(String studentId)
    {
        return orderInfoDao.allUserUnPayOrder(studentId);
    }

    @Override
    public ResultVo orderByPage(int start, int size)
    {
        int startOrder = (start - 1) * size;
        List<OrderInfo> pageOrder = orderInfoDao.orderInfoPage(startOrder, size);
        int totalOrder = orderInfoDao.adminCountOrder();
        Map<Integer, List<OrderInfo>> map = new HashMap<>();
        map.put(totalOrder, pageOrder);
        return ResultVo.success(map);
    }
}
