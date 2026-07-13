package com.intership.dao;

import com.intership.pojo.entity.Carpool;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ICarpoolDao
{
    // 查询所有拼车
    List<Carpool> adminAllCarpool();

    //用户查看所有拼车单
    List<Carpool> userAllCarpool(@Param("userId") String userId);

    //管理员审核拼车单
    void checkCarpool(@Param("id") String carNo, @Param("checkStatus") int checkStatus);

    // 管理员删除拼车, 用户取消拼车单(发起人)
    void deleteCarpool(@Param("id") String id);

    //用户发布拼车单
    void insertCarpool(Carpool carpool);

    // 用户查看自己正在发布的拼车单
    List<Carpool> userPublishCarpool(@Param("studentId") String userId);

    //用户加入拼车人数+1
    void increseCurrentNum(String carNo);

    //用户退出拼车人数-1
    void subCurrentNum(String carNo);

    //获取用户拼车单信息
    Carpool selectCarpoolById(@Param("carNo") String carNo);

    //管理员查寻所有拼车单数量
    int adminCountCarpool();

    //管理员分页展示所有拼车单
    List<Carpool> adminPageCarpool(@Param("start") int start, @Param("size") int size);

    //获取所有用户参与主单信息
    List<Carpool> getAllJoin(@Param("userId") String userId);

}
