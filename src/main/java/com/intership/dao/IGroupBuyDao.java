package com.intership.dao;

import com.intership.pojo.entity.GroupBuy;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface IGroupBuyDao
{
    //管理员查询所有拼团单
    List<GroupBuy> allAdminGroupBuy(@Param("groupNo") String groupNo, @Param("userId") String userId);

    //用户查看所有拼团单
    List<GroupBuy> allUserGroupBuy(@Param("currentUserId") String currentUserId, @Param("groupNo") String groupNo, @Param("userId") String userId);

    //管理员审核拼团单
    void checkGroupBuy(@Param("groupNo") String groupNo, @Param("checkStatus") int checkStatus);

    //管理员删除拼团单(主单),用户取消拼团单(发起人)
    void deleteGroupBuy(@Param("groupNo") String groupNo);

    //用户发布拼团单
    void publish(@Param("groupBuy") GroupBuy groupBuy);

    //用户加入拼团人数+1
    void increaseCurrentNum(@Param("groupNo") String groupNo);

    //用户取消拼团人数-1
    void subCurrentNum(@Param("groupNo") String groupNo);

    //用户查看自己发布的拼团单
    List<GroupBuy> getUserGroupBuy(@Param("userId") String userId);

    //获取用户拼团单信息
    GroupBuy getGroupBuyByNo(@Param("groupNo") String groupNo);

    //用户参与的所有拼团单信息
    List<GroupBuy> getAllGroupBuy(@Param("userId") String userId);

    //管理员查询所有拼团单数量
    int adminCountGroupBuy();

    //管理员分页展示所有拼团单
    List<GroupBuy> adminPageGroupBuy(@Param("start") int start, @Param("size") int size);

}
