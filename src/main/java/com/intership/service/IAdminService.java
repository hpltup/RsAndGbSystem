package com.intership.service;

import com.intership.pojo.entity.Admin;

public interface IAdminService
{
    Admin login(String username, String password);

    Admin getById(Long id);
}
