package com.intership.dao;

import com.intership.pojo.entity.GroupJoin;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface IGroupJoinDao
{
    //管理删除拼团单子单，用户取消拼团单(发起人)
    void deleteGroupJoin(String groupNo);

    //用户发起拼团后自动加入子单，用户参与拼团
    void insertGroupJoin(GroupJoin groupJoin);

    //用户取消拼团(非发起人)
    void cancelJoin(String groupId,String userId);

    //获取用户拼团子单信息
    List<GroupJoin> getJoin(@Param("userId") String userId);

    //获取相对应拼车子单信息
    List<GroupJoin> getJoinByGroupId(@Param("groupId") String groupId);
}
