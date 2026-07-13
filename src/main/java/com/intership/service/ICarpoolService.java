package com.intership.service;

import com.intership.pojo.entity.Carpool;
import com.intership.pojo.vo.ResultVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ICarpoolService
{
    //管理员查询拼车单
    List<Carpool> adminAllCarpool();

    //管理员审核拼车单
    void checkCarpool(String carNo, int checkStatus);

    //用户查看所有拼车单
    List<Carpool> userAllCarpool(String userId);

    //管理员删除拼车单, 用户取消拼车单(发起人)
    void deleteCarpool(String carpoolId);

    //用户查询正在发起的拼车单
    List<Carpool> userPulishCarpool(String userId);

    //用户发布拼车单
    void insertCarpool(Carpool carpool);

    //获取用户参与主单信息
    Carpool getJoin(String carNo);

    //获取所有用户参与主单
    List<Carpool> getAllJoin(String userId);

    //管理员分页查询所有拼车单
    ResultVo adminPageCarpool(int start, int size);

}
