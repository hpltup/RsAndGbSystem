package com.intership.controller.user;


import com.intership.pojo.entity.GroupBuy;
import com.intership.pojo.entity.GroupJoin;
import com.intership.pojo.vo.ResultVo;
import com.intership.service.IGroupBuyService;
import com.intership.service.IGroupJoinService;
import com.intership.service.IUserService;
import com.intership.utils.JwtUtil;
import com.intership.utils.RandomUtil;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user/groupbuy")
public class UserGroupbuyController
{
    @Resource
    private IGroupBuyService groupBuyService;

    @Resource
    private IGroupJoinService groupJoinService;

    @Resource
    private IUserService userService;

    @Resource
    private JwtUtil jwtUtil;

    //用户查看所有拼团单
    @GetMapping("/allGroupBuy")
    public ResultVo allGroupBuy(@RequestParam(value = "groupNo", required = false) String groupNo, @RequestParam(value = "userId", required = false) String userId, HttpServletRequest request)
    {
        String token = request.getHeader("token");
        String currentUserId = jwtUtil.getUserId(token);
        List<GroupBuy> allGroupBuy = groupBuyService.allUserGroupBuy(currentUserId, groupNo, userId);
        return ResultVo.success(allGroupBuy);
    }

    //用户发布拼团单
    @PostMapping("/publish")
    public ResultVo publishGroupBuy(@RequestBody GroupBuy groupBuy)
    {
        groupBuy.setGroupNo(RandomUtil.generateGroupNo());
        groupBuy.setCurrentNum(1);
        groupBuyService.publish(groupBuy);
        GroupJoin groupJoin = new GroupJoin();
        groupJoin.setGroupId(groupBuy.getGroupNo());
        groupJoin.setUserId(groupBuy.getUserId());
        groupJoin.setStatus(0);
        groupJoinService.join(groupJoin);
        return ResultVo.success("发布成功");
    }

    //用户加入拼团(非发起人)
    @PostMapping("/joinGroupBuy")
    public ResultVo joinGroupBuy(@RequestParam("groupId") String groupId, @RequestParam("studentId") String userId)
    {
        groupJoinService.joinByUser(groupId, userId);
        return ResultVo.success("加入成功");
    }

    //用户取消拼团(发起人)
    @DeleteMapping("/deleteGroupBuy")
    public ResultVo deleteGroupBuy(@RequestParam("groupId") String groupId)
    {
        groupBuyService.deleteGroupBuy(groupId);
        groupJoinService.deleteJoin(groupId);
        return ResultVo.success("取消拼团成功");
    }

    //用户取消拼团(非发起人)
    @DeleteMapping("/deleteJoin")
    public ResultVo deleteJoin(@RequestParam("groupId") String groupId, @RequestParam("userId") String userId)
    {
        groupJoinService.cancelJoin(groupId, userId);
        return ResultVo.success("取消拼团成功");
    }

    // 用户支付拼团
    @PostMapping("/payGroup")
    public ResultVo payGroup(@RequestParam("groupNo") String groupNo, HttpServletRequest request)
    {
        String token = request.getHeader("token");
        String userId = jwtUtil.getUserId(token);
        return userService.payGroupBuy(groupNo, userId);
    }

}
