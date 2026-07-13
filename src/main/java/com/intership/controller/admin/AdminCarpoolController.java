package com.intership.controller.admin;

import com.intership.pojo.entity.Carpool;
import com.intership.pojo.vo.ResultVo;
import com.intership.service.ICarpoolJoinService;
import com.intership.service.ICarpoolService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/carpool")
public class AdminCarpoolController
{
    @Resource
    private ICarpoolService carpoolService;

    @Resource
    private ICarpoolJoinService carpoolJoinService;

    //管理员获取所有拼车信息
    @GetMapping("/allCarpool")
    public ResultVo allCarpool()
    {
        List<Carpool> allCarpool = carpoolService.adminAllCarpool();
        return ResultVo.success(allCarpool);
    }

    //管理员审核拼车单
    @PutMapping("/checkCarpool")
    public ResultVo checkCarpool(@RequestParam("id") String carpoolId, @RequestParam("checkStatus") int checkStatus)
    {
        carpoolService.checkCarpool(carpoolId, checkStatus);
        return ResultVo.success("审核完成");
    }

    //管理员删除拼车单
    @DeleteMapping("/deleteCarpool")
    public ResultVo deleteCarpool(@RequestParam("carpoolId") String carpoolId)
    {
        carpoolService.deleteCarpool(carpoolId);
        carpoolJoinService.deleteJoin(carpoolId);
        return ResultVo.success("删除成功");
    }

    //管理员分页查询所有拼车单
    @GetMapping("/pageCarpool")
    public ResultVo pageCarpool(@RequestParam("start") int start, @RequestParam("size") int size)
    {
        return carpoolService.adminPageCarpool(start, size);
    }

}
