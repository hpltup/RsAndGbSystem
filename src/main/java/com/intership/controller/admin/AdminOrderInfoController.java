package com.intership.controller.admin;

import com.intership.pojo.vo.ResultVo;
import com.intership.service.IOrderInfoService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin/orderInfo")
public class AdminOrderInfoController
{
    @Resource
    private IOrderInfoService orderInfoService;

    @GetMapping("/list")
    public ResultVo allOrderList(@RequestParam(value = "orderNo", required = false) String orderNo,
                                 @RequestParam(value = "studentId", required = false)String studentId,
                                 @RequestParam(value = "payStatus", required = false) Integer payStatus)
    {
        return ResultVo.success(orderInfoService.allAdminOrderInfo(orderNo, studentId, payStatus));
    }

    //订单分页查询
    @GetMapping("/page")
    public ResultVo orderPage(@RequestParam("start") int start, @RequestParam("size") int size)
    {
        return orderInfoService.orderByPage(start, size);
    }
}
