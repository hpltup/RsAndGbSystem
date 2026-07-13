package com.intership.service;

import com.intership.pojo.entity.GroupBuy;
import com.intership.pojo.vo.ResultVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface IGroupBuyService
{
    //管理员查询所有拼团单
    List<GroupBuy> allAdminGroupBuy(String groupNo, String userId);

    //管理员审核拼团单
    void checkGroupBuy(String groupNo, int checkStatus);

    //管理员删除拼团单(主单),用户取消拼团单(发起人)
    void deleteGroupBuy(String groupNo);

    //用户查看所有拼团单
    List<GroupBuy> allUserGroupBuy(String currentUserId, String groupNo, String userId);

    //用户发布拼团单
    void publish(GroupBuy groupBuy);

    //用户查看自己发布的拼团单
    List<GroupBuy> getUserGroupBuy(String userId);

    //获取用户拼团单信息
    GroupBuy getGroupBuyByNo(String groupNo);

    //用户参与的所有拼团单信息
    List<GroupBuy> getAllGroupBuy(String userId);

    //管理员分页查询所有拼团单
    ResultVo adminGroupBuyPage(int start, int size);
}
