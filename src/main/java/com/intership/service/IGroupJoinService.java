package com.intership.service;

import com.intership.pojo.entity.GroupJoin;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface IGroupJoinService
{
    //管理员删除拼团单(子单),用户取消拼团(发起人)
    void deleteJoin(String groupNo);

    //用户发起拼团后自动加入子单
    void join(GroupJoin groupJoin);

    //用户加入拼团
    void joinByUser(String groupId, String userId);

    //用户取消拼团
    void cancelJoin(String groupId, String userId);

    //获取用户拼团子单信息
    List<GroupJoin> getJoin(String userId);
}
