package com.intership.service.impl;

import com.intership.dao.ICarpoolDao;
import com.intership.dao.ICarpoolJoinDao;
import com.intership.dao.IOrderInfoDao;
import com.intership.pojo.entity.Carpool;
import com.intership.pojo.entity.CarpoolJoin;
import com.intership.pojo.entity.OrderInfo;
import com.intership.pojo.entity.User;
import com.intership.service.ICarpoolJoinService;
import com.intership.utils.RandomUtil;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Objects;

@Service
public class CarpoolJoinServiceImpl implements ICarpoolJoinService
{
    @Resource
    private ICarpoolDao carpoolDao;

    @Resource
    private ICarpoolJoinDao carpoolJoinDao;

    @Resource
    private IOrderInfoDao orderInfoDao;

    //管理员删除拼车单
    @Override
    public void deleteJoin(String id)
    {
        carpoolJoinDao.delete(id);
    }

    @Override
    public void joinCarpool (CarpoolJoin carpoolJoin)
    {
        carpoolJoinDao.insertJoin(carpoolJoin);
    }

    @Override
    public void joinCarpoolByUser(String carpoolId, String userId)
    {
        CarpoolJoin carpoolJoin = new CarpoolJoin();
        carpoolJoin.setCarpoolId(carpoolId);
        carpoolJoin.setUserId(userId);
        carpoolDao.increseCurrentNum(carpoolId);
        carpoolJoinDao.insertJoin(carpoolJoin);
        Carpool carpool = carpoolDao.selectCarpoolById(carpoolId);
        if (Objects.equals(carpool.getCurrentNum(), carpool.getMaxNum()))
        {
            List<CarpoolJoin> allCarpoolJoin_temp = carpoolJoinDao.getAllGroupJoin(carpoolId);
            for(CarpoolJoin allCarpoolJoin : allCarpoolJoin_temp)
            {
                OrderInfo orderInfo = new OrderInfo();
                orderInfo.setOrderNo(RandomUtil.generateOrderNo());
                orderInfo.setUserId(allCarpoolJoin.getUserId());
                orderInfo.setBizType(2);
                orderInfo.setBizId(allCarpoolJoin.getCarpoolId());
                orderInfo.setPrice(carpool.getPrice().divide(
                        new BigDecimal(carpool.getCurrentNum()),
                        2,  // 保留2位小数
                        RoundingMode.HALF_UP  // 四舍五入
                ));
                orderInfo.setTargetPayNum(carpool.getMaxNum());
                orderInfo.setPayNum(0);
                orderInfoDao.insertOrderInfo(orderInfo);
            }
            carpoolDao.deleteCarpool(carpoolId);
            carpoolJoinDao.delete(carpoolId);
        }
    }

    @Override
    public void cancelJoin(String carpoolId, String userId)
    {
        carpoolDao.subCurrentNum(carpoolId);
        carpoolJoinDao.deleteJoin(carpoolId, userId);
    }

    @Override
    public List<CarpoolJoin> getJoin(String userId)
    {
        return carpoolJoinDao.getJoin(userId);
    }

}
