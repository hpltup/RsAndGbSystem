package com.intership.service.impl;

import com.intership.dao.IOrderInfoDao;
import com.intership.dao.IUserDao;
import com.intership.pojo.entity.OrderInfo;
import com.intership.pojo.entity.User;
import com.intership.pojo.vo.ResultVo;
import com.intership.service.IUserService;
import com.intership.utils.JwtUtil;
import jakarta.annotation.Resource;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserServiceImpl implements IUserService
{
    @Resource
    private IUserDao userDao;

    @Resource
    private IOrderInfoDao orderInfoDao;

    @Resource
    private PasswordEncoder passwordEncoder;

    @Resource
    private JwtUtil jwtUtil;

    @Override
    public List<User> allUser(String studentId, String username)
    {
        return userDao.allUser(studentId, username);
    }

    @Override
    public void banUser(String userId, Integer status)
    {
        userDao.banUser(userId, status);
    }

    @Override
    public ResultVo login(String studentId, String password)
    {
        int count = userDao.existsByStudentId(studentId);
        if (count == 0)
        {
            return ResultVo.error("学号不存在");
        }
        User user = userDao.login(studentId);
        boolean ok = passwordEncoder.matches(password, user.getPassword());
        if (!ok)
        {
            return ResultVo.error("密码错误");
        }
        if (user.getStatus() == 1)
        {
            return ResultVo.error("用户已被禁用");
        }
        String token = jwtUtil.createUserToken(user.getStudentId());
        Map<String, Object> map = new HashMap<>();
        map.put("user", user);
        map.put("token", token);
        return ResultVo.success(map);
    }

    @Override
    public ResultVo registry(User user)
    {
        int count = userDao.existsByStudentId(user.getStudentId());
        if (count > 0)
        {
            return ResultVo.error("学号已存在");
        }

        String password = passwordEncoder.encode(user.getPassword());
        user.setPassword(password);
        user.setStatus(0);
        userDao.register(user);
        return ResultVo.success("注册成功");
    }

    @Override
    public ResultVo getById(String id)
    {
        User user = userDao.getById(id);
        return ResultVo.success(user);
    }

    @Override
    public ResultVo update(User user)
    {
        if(user.getPassword() != null)
        {
            String password = passwordEncoder.encode(user.getPassword());
            user.setPassword(password);
        }
        userDao.updateUserInfo(user);
        return ResultVo.success("修改成功");
    }

    @Override
    public ResultVo payCarpool(String carNo, String userId)
    {
        orderInfoDao.payCarpool(carNo, userId);
        return ResultVo.success("支付拼车成功");
    }

    @Override
    public ResultVo payGroupBuy(String groupNo, String userId)
    {
        orderInfoDao.payGroupBuy(groupNo, userId);
        return ResultVo.success("支付拼团成功");
    }

    @Override
    public ResultVo userByPage(int start, int size)
    {
        int startUser = (start - 1) * size;
        List<User> pageUser = userDao.allUserByPage(startUser, size);
        int totalUser = userDao.allUserCount();
        Map<Integer, List<User>> map = new HashMap<>();
        map.put(totalUser, pageUser);
        return ResultVo.success(map);
    }


}
