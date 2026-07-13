package com.intership.controller.admin;


import com.intership.pojo.entity.Admin;
import com.intership.service.IAdminService;
import com.intership.utils.JwtUtil;
import com.intership.pojo.vo.ResultVo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/admin")
public class AdminController
{
    @Resource
    private IAdminService adminService;

    @Resource
    private JwtUtil jwtUtil;

    // 管理员登录 —— 返回 JWT
    @PostMapping("/login")
    public ResultVo login(@RequestBody Map<String, String> map_input)
    {
        String username = map_input.get("username");
        String password = map_input.get("password");
        Admin admin = adminService.login(username, password);

        if (admin == null)
        {
            return ResultVo.error("账号或密码错误");
        }

        // 生成 JWT
        String token = jwtUtil.createToken(admin.getId());

        // 返回 token + 管理员信息
        Map<String, Object> map = new HashMap<>();
        map.put("admin", admin);
        map.put("token", token);

        return ResultVo.success(map);
    }

    // 登出（JWT 无需后端处理，前端删除 token 即可）
    @PostMapping("/logout")
    public ResultVo logout()
    {
        return ResultVo.success("登出成功");
    }

    // 根据 token 获取当前管理员信息
    @GetMapping("/getInfo")
    public ResultVo getInfo(HttpServletRequest request)
    {
        String token = request.getHeader("token");
        Long adminId = jwtUtil.getAdminId(token);
        Admin admin = adminService.getById(adminId);
        return ResultVo.success(admin);
    }
}