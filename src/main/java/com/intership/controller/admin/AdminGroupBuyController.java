package com.intership.controller.admin;

import com.intership.pojo.entity.GroupBuy;
import com.intership.pojo.vo.ResultVo;
import com.intership.service.IGroupBuyService;
import com.intership.service.IGroupJoinService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/groupBuy")
public class AdminGroupBuyController
{
    @Resource
    private IGroupBuyService groupBuyService;

    @Resource
    private IGroupJoinService groupJoinService;

    //管理员查询所有拼团单
    @GetMapping("/allGroupBuy")
    public ResultVo allGroupBuy(@RequestParam(value = "groupNo", required = false) String groupNo, @RequestParam(value = "userId", required = false) String userId)
    {
        List<GroupBuy> allgroup = groupBuyService.allAdminGroupBuy(groupNo, userId);
        return ResultVo.success(allgroup);
    }

    //管理员审核拼团单
    @PutMapping("/checkGroupBuy")
    public ResultVo checkGroupBuy(@RequestParam("groupNo") String groupNo, @RequestParam("checkStatus") int checkStatus)
    {
        groupBuyService.checkGroupBuy(groupNo, checkStatus);
        return ResultVo.success("审核完成");
    }

    //管理员删除拼团单(主单，子单一起删除)
    @DeleteMapping("/deleteGroupBuy")
    public ResultVo deleteGroupBuy(@RequestParam("groupNo") String groupNo)
    {
        groupBuyService.deleteGroupBuy(groupNo);
        groupJoinService.deleteJoin(groupNo);
        return ResultVo.success("删除成功");
    }

    //管理员分页查询所有拼团单
    @GetMapping("/pageGroupBuy")
    public ResultVo pageGroupBuy(@RequestParam("start") int start, @RequestParam("size") int size)
    {
        return groupBuyService.adminGroupBuyPage(start, size);
    }
}
