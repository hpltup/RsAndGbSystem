package com.intership.controller.user;

import com.intership.dao.IUserDao;
import com.intership.pojo.entity.User;
import com.intership.pojo.vo.ResultVo;
import com.intership.service.IUserService;
import com.intership.utils.JwtUtil;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController
{
    @Resource
    private IUserService userService;


    @Resource
    private JwtUtil jwtUtil;

    // 登录
    @PostMapping("/login")
    public ResultVo login(@RequestBody Map<String, String> map_input)
    {
        String studentId = map_input.get("studentId");
        String password = map_input.get("password");
        return userService.login(studentId, password);
    }

    @PostMapping("/registry")
    public ResultVo registry(@RequestBody User user)
    {
        return userService.registry(user);
    }

    @GetMapping("/logout")
    public ResultVo logout()
    {
        return ResultVo.success("登出成功");
    }

    @GetMapping("/getInfo")
    public ResultVo getInfo(HttpServletRequest request)
    {
        String token = request.getHeader("token");
        String studentId = jwtUtil.getUserId(token);
        return userService.getById(studentId);
    }
}
