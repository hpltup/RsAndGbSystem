package com.intership.service.impl;

import com.intership.dao.IAdminDao;
import com.intership.pojo.entity.Admin;
import com.intership.service.IAdminService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

@Service
public class AdminServiceImpl implements IAdminService
{
    @Resource
    private IAdminDao adminDao;

    @Override
    public Admin login(String username, String password)
    {
        return adminDao.login(username, password);
    }

    @Override
    public Admin getById(Long id)
    {
        return adminDao.getById(id);
    }


}
