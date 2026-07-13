package com.intership.controller.user;

import com.intership.pojo.entity.Carpool;
import com.intership.pojo.entity.CarpoolJoin;
import com.intership.pojo.vo.ResultVo;
import com.intership.service.ICarpoolJoinService;
import com.intership.service.ICarpoolService;
import com.intership.service.IUserService;
import com.intership.utils.AIUtil;
import com.intership.utils.JwtUtil;
import com.intership.utils.RandomUtil;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/user/carpool")
public class UserCarpoolController
{
    @Resource
    private ICarpoolService carpoolService;

    @Resource
    private ICarpoolJoinService carpoolJoinService;

    @Resource
    private IUserService userService;

    @Resource
    private JwtUtil jwtUtil;

    //用户查看所有拼车单
    @GetMapping("/allCarpool")
    public ResultVo allCarpool(HttpServletRequest request)
    {
        String token = request.getHeader("token");
        String userId = jwtUtil.getUserId(token);
        List<Carpool> carpoolList = carpoolService.userAllCarpool(userId);
        return ResultVo.success(carpoolList);
    }

    // 用户发布拼车
    @PostMapping("/publish")
    public ResultVo publish(@RequestBody Carpool carpool) throws IOException
    {
        carpool.setCarNo(RandomUtil.generateCarNo());
        carpool.setCurrentNum(0);
        BigDecimal price = AIUtil.getCarpoolPrice(carpool.getStartPoint(), carpool.getEndPoint(), carpool.getDistance());
        carpool.setPrice(price);
        carpoolService.insertCarpool(carpool);
        CarpoolJoin carpoolJoin = new CarpoolJoin();
        carpoolJoin.setCarpoolId(carpool.getCarNo());
        carpoolJoin.setUserId(carpool.getUserId());
        carpoolJoinService.joinCarpool(carpoolJoin);
        return ResultVo.success("发布成功");
    }

    //用户加入拼车
    @PostMapping("/join")
    public ResultVo joinCarpool(@RequestParam("carpoolId") String carpoolId, @RequestParam("userId") String userId)
    {
        carpoolJoinService.joinCarpoolByUser(carpoolId, userId);
        return ResultVo.success("加入成功");
    }

    //用户退出拼车(发起人)
    @DeleteMapping("/cancel")
    public ResultVo cancelCarpool(@RequestParam("carpoolId") String carpoolId)
    {
        carpoolService.deleteCarpool(carpoolId);
        carpoolJoinService.deleteJoin(carpoolId);
        return ResultVo.success("取消拼车成功");
    }

    //用户取消拼车(非发起人)
    @DeleteMapping("/exit")
    public ResultVo exitCarpool(@RequestParam("carpoolId") String carpoolId, @RequestParam("userId") String userId)
    {
        carpoolJoinService.cancelJoin(carpoolId, userId);
        return ResultVo.success("退出拼车成功");
    }

    // 用户支付拼车
    @PostMapping("/payCarpool")
    public ResultVo payCarpool(@RequestParam("carNo") String carNo, HttpServletRequest request)
    {
        String token = request.getHeader("token");
        String userId = jwtUtil.getUserId(token);
        return userService.payCarpool(carNo, userId);
    }
}
