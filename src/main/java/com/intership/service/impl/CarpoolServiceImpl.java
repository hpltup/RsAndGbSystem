package com.intership.service.impl;

import com.intership.dao.ICarpoolDao;
import com.intership.dao.ICarpoolJoinDao;
import com.intership.pojo.entity.Carpool;
import com.intership.pojo.entity.OrderInfo;
import com.intership.pojo.vo.ResultVo;
import com.intership.service.ICarpoolService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CarpoolServiceImpl implements ICarpoolService
{
    @Resource
    private ICarpoolDao carpoolDao;

    @Resource
    private ICarpoolJoinDao carpoolJoinDao;

    @Override
    public List<Carpool> adminAllCarpool()
    {
        return carpoolDao.adminAllCarpool();
    }

    @Override
    public void checkCarpool(String carNo, int checkStatus)
    {
        carpoolDao.checkCarpool(carNo, checkStatus);
    }

    @Override
    public List<Carpool> userAllCarpool(String userId)
    {
        return carpoolDao.userAllCarpool(userId);
    }

    @Override
    public void deleteCarpool(String carpoolId)
    {
        carpoolDao.deleteCarpool(carpoolId);
    }

    @Override
    public List<Carpool> userPulishCarpool(String userId)
    {
        return carpoolDao.userPublishCarpool(userId);
    }

    @Override
    public void insertCarpool(Carpool carpool)
    {
        carpool.setCurrentNum(carpool.getCurrentNum() + 1);
        carpoolDao.insertCarpool(carpool);
    }

    @Override
    public Carpool getJoin(String carNo)
    {
        return carpoolDao.selectCarpoolById(carNo);
    }

    @Override
    public List<Carpool> getAllJoin(String userId)
    {
        return carpoolDao.getAllJoin(userId);
    }

    @Override
    public ResultVo adminPageCarpool(int start, int size)
    {
        int startCarpool = (start - 1) * size;
        List<Carpool> pageCarpool = carpoolDao.adminPageCarpool(startCarpool, size);
        int totalCarpool = carpoolDao.adminCountCarpool();
        Map<Integer, List<Carpool>> map = new HashMap<>();
        map.put(totalCarpool, pageCarpool);
        return ResultVo.success(map);
    }
}
