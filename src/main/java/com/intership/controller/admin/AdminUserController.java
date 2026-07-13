package com.intership.controller.admin;

import com.intership.pojo.entity.User;
import com.intership.pojo.vo.ResultVo;
import com.intership.service.IUserService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/user")
public class AdminUserController
{
    @Resource
    private IUserService userService;

    // 用户列表 + 搜索
    @GetMapping("/list")
    public ResultVo allUserList(@RequestParam(value = "studentId", required = false) String studentId, @RequestParam(value = "username", required = false) String username)
    {
        List<User> allUser = userService.allUser(studentId, username);
        return ResultVo.success(allUser);
    }

    // 禁用 / 解禁用户
    @PostMapping("/ban")
    public ResultVo banUser(@RequestParam("studentId") String userId, @RequestParam("status") Integer status)
    {
        userService.banUser(userId, status);
        return ResultVo.success("操作成功");
    }

    //用户分页查询
    @GetMapping("/showByPage")
    public ResultVo userByPage(@RequestParam("start") int start, @RequestParam("size") int size)
    {
        return userService.userByPage(start, size);
    }
}
