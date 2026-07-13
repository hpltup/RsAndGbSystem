package com.intership.service.impl;

import com.intership.dao.IGroupBuyDao;
import com.intership.dao.IGroupJoinDao;
import com.intership.dao.IOrderInfoDao;
import com.intership.pojo.entity.GroupBuy;
import com.intership.pojo.entity.GroupJoin;
import com.intership.pojo.entity.OrderInfo;
import com.intership.service.IGroupJoinService;
import com.intership.utils.RandomUtil;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class GroupJoinServiceImpl implements IGroupJoinService
{
    @Resource
    private IGroupBuyDao groupBuyDao;

    @Resource
    private IGroupJoinDao groupJoinDao;

    @Resource
    private IOrderInfoDao orderInfoDao;

    @Override
    public void deleteJoin(String groupId)
    {
        groupJoinDao.deleteGroupJoin(groupId);
    }

    @Override
    public void join(GroupJoin groupJoin)
    {
        groupJoinDao.insertGroupJoin(groupJoin);
    }

    @Override
    public void joinByUser(String groupId, String userId)
    {
        GroupJoin groupJoin = new GroupJoin();
        groupJoin.setGroupId(groupId);
        groupJoin.setUserId(userId);
        groupBuyDao.increaseCurrentNum(groupId);
        groupJoinDao.insertGroupJoin(groupJoin);
        GroupBuy groupBuy = groupBuyDao.getGroupBuyByNo(groupId);
        if(Objects.equals(groupBuy.getCurrentNum(), groupBuy.getTargetNum()))
        {
            List<GroupJoin> allGroupJoin_temp = groupJoinDao.getJoinByGroupId(groupId);
            for (GroupJoin allGroupJoin : allGroupJoin_temp)
            {
                OrderInfo orderInfo = new OrderInfo();
                orderInfo.setOrderNo(RandomUtil.generateOrderNo());
                orderInfo.setUserId(allGroupJoin.getUserId());
                orderInfo.setBizType(1);
                orderInfo.setBizId(allGroupJoin.getGroupId());
                orderInfo.setPrice(groupBuy.getSinglePrice());
                orderInfo.setTargetPayNum(groupBuy.getTargetNum());
                orderInfo.setPayNum(0);
                orderInfoDao.insertOrderInfo(orderInfo);
            }
            groupBuyDao.deleteGroupBuy(groupId);
            groupJoinDao.deleteGroupJoin(groupId);
        }
    }

    @Override
    public void cancelJoin(String groupId, String userId)
    {
        groupBuyDao.subCurrentNum(groupId);
        groupJoinDao.cancelJoin(groupId, userId);
    }

    @Override
    public List<GroupJoin> getJoin(String userId)
    {
        return groupJoinDao.getJoin(userId);
    }
}
