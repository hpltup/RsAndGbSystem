package com.intership.service;

import com.intership.pojo.entity.Notice;
import com.intership.pojo.vo.ResultVo;

import java.util.List;

public interface INoticeService
{
    List<Notice> allNotice();

    void addNotice(Notice notice);

    void deleteNoticeById(Long id);

    //分页展示所有公告
    ResultVo allNoticeByPage(int page, int size);
}
