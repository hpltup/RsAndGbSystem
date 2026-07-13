package com.intership.service.impl;

import com.intership.dao.IGroupBuyDao;
import com.intership.dao.IGroupJoinDao;
import com.intership.pojo.entity.GroupBuy;
import com.intership.pojo.entity.OrderInfo;
import com.intership.pojo.vo.ResultVo;
import com.intership.service.IGroupBuyService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class GroupBuyServiceImpl implements IGroupBuyService
{
    @Resource
    private IGroupBuyDao groupBuyDao;

    @Override
    public List<GroupBuy> allAdminGroupBuy(String groupNo, String userId)
    {
        return groupBuyDao.allAdminGroupBuy(groupNo, userId);
    }

    @Override
    public void checkGroupBuy(String groupNo, int checkStatus)
    {
        groupBuyDao.checkGroupBuy(groupNo, checkStatus);
    }

    @Override
    public void deleteGroupBuy(String groupNo)
    {
        groupBuyDao.deleteGroupBuy(groupNo);
    }

    @Override
    public List<GroupBuy> allUserGroupBuy(String currentUserId, String groupNo, String userId)
    {
        return groupBuyDao.allUserGroupBuy(currentUserId, groupNo, userId);
    }

    @Override
    public void publish(GroupBuy groupBuy)
    {
        groupBuyDao.publish(groupBuy);
    }

    @Override
    public List<GroupBuy> getUserGroupBuy(String userId)
    {
        return groupBuyDao.getUserGroupBuy(userId);
    }

    @Override
    public GroupBuy getGroupBuyByNo(String groupNo)
    {
        return groupBuyDao.getGroupBuyByNo(groupNo);
    }

    @Override
    public List<GroupBuy> getAllGroupBuy(String userId)
    {
        return groupBuyDao.getAllGroupBuy(userId);
    }

    @Override
    public ResultVo adminGroupBuyPage(int start, int size)
    {
        int startGroupBuy = (start - 1) * size;
        List<GroupBuy> pageGroupBuy = groupBuyDao.adminPageGroupBuy(startGroupBuy, size);
        int totalGroupBuy = groupBuyDao.adminCountGroupBuy();
        Map<Integer, List<GroupBuy>> map = new HashMap<>();
        map.put(totalGroupBuy, pageGroupBuy);
        return ResultVo.success(map);
    }
}
