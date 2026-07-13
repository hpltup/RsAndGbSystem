package com.intership.dao;

import com.intership.pojo.entity.CarpoolJoin;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ICarpoolJoinDao
{
    //管理员删除拼车子单
    void delete(String id);

    //用户发起拼车后自动加入拼车子单,用户参与拼车
    void insertJoin(CarpoolJoin carpoolJoin);

    //用户取消拼单(非发起人)
    void deleteJoin(String carpoolId, String userId);

    //获取用户参与拼车子单信息
    List<CarpoolJoin> getJoin(@Param("userId") String userId);

    //获取主单下所有拼车子单信息
    List<CarpoolJoin> getAllGroupJoin(@Param("carpoolId") String carpoolId);

}
