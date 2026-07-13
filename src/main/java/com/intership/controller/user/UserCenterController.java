package com.intership.controller.user;

import com.intership.pojo.entity.*;
import com.intership.pojo.vo.ResultVo;
import com.intership.service.*;
import com.intership.utils.JwtUtil;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user/center")
public class UserCenterController
{
    @Resource
    private IOrderInfoService orderInfoService;

    @Resource
    private ICarpoolService carpoolService;

    @Resource
    private IUserService userService;

    @Resource
    private ICarpoolJoinService carpoolJoinService;

    @Resource
    private IGroupBuyService groupBuyService;

    @Resource
    private IGroupJoinService groupJoinService;

    @Resource
    private JwtUtil jwtUtil;

    //用户查看所有已付款订单信息
    @GetMapping("/allUserPayOrder")
    public ResultVo allUserPayOrder(HttpServletRequest request)
    {
        String studentId = (String) request.getSession().getAttribute("userId");
        List<OrderInfo> allUserPayOrder = orderInfoService.allUserPayOrder(studentId);
        return ResultVo.success(allUserPayOrder);
    }

    //用户查看所有未付款订单信息
    @GetMapping("/allUserUnPayOrder")
    public ResultVo allUserUnPayOrder(HttpServletRequest request)
    {
        String token = request.getHeader("token");
        String studentId = jwtUtil.getUserId(token);
        List<OrderInfo> allUserUnPayOrder = orderInfoService.allUserUnPayOrder(studentId);
        return ResultVo.success(allUserUnPayOrder);
    }

    //用户查看自己正在发布的拼车单
    @GetMapping("/userPublishCarpool")
    public ResultVo userPulishCarpool(@RequestParam("studentId") String studentId)
    {
        List<Carpool> allPublishCarpool = carpoolService.userPulishCarpool(studentId);
        return ResultVo.success(allPublishCarpool);
    }

    //用户查看自己正在参与的拼车单
    @GetMapping("/userJoinCarpool")
    public ResultVo userJoinCarpool(@RequestParam("studentId") String studentId)
    {
        List<CarpoolJoin> carpoolJoin = carpoolJoinService.getJoin(studentId);
        if (carpoolJoin == null)
        {
            return ResultVo.success(null);
        }
        List<Carpool> allCarpool = carpoolService.getAllJoin(studentId);
        return ResultVo.success(allCarpool);
    }

    //用户查看自己发布拼团单
    @GetMapping("/userPublishGroupBuy")
    public ResultVo userPublishGroupBuy(@RequestParam("studentId") String studentId)
    {
        List<GroupBuy> allPublishGroupBuy = groupBuyService.getUserGroupBuy(studentId);
        return ResultVo.success(allPublishGroupBuy);
    }

    //用户查看自己参与的拼团单
    @GetMapping("/userJoinGroupBuy")
    public ResultVo userJoinGroupBuy(@RequestParam("studentId") String studentId)
    {
        List<GroupJoin> groupJoin = groupJoinService.getJoin(studentId);
        if (groupJoin == null)
        {
            return ResultVo.error("当前未参与任何拼团单");
        }
        List<GroupBuy> allGroupBuy = groupBuyService.getAllGroupBuy(studentId);
        return ResultVo.success(allGroupBuy);
    }

    //编辑用户信息
    @PostMapping("/editUserInfo")
    public ResultVo editUserInfo(@RequestBody User user)
    {
        return userService.update(user);
    }
}
