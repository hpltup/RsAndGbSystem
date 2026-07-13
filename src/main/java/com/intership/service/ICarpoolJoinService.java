package com.intership.service;

import com.intership.pojo.entity.CarpoolJoin;
import com.intership.pojo.entity.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ICarpoolJoinService
{
    //管理员删除拼车子单
    void deleteJoin(String id);

    //用户发起拼车后自动加入子单
    void joinCarpool(CarpoolJoin carpoolJoin);

    //其他用户加入拼车
    void joinCarpoolByUser(String carpoolId, String userId);

    //用户取消拼车(非发起人)
    void cancelJoin(String carpoolId, String userId);

    //用户获取参与拼车子单信息
    List<CarpoolJoin> getJoin(String userId);
}
