package com.intership.service.impl;

import com.intership.dao.INoticeDao;
import com.intership.pojo.entity.Notice;
import com.intership.pojo.vo.ResultVo;
import com.intership.service.INoticeService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class NoticeServiceImpl implements INoticeService
{
    @Resource
    private INoticeDao noticeDao;

    @Override
    public List<Notice> allNotice()
    {
        return noticeDao.allNotice();
    }

    @Override
    public void addNotice(Notice notice)
    {
        noticeDao.insertNotice(notice);
    }

    @Override
    public void deleteNoticeById(Long id)
    {
        noticeDao.deleteNoticeById(id);
    }

    @Override
    public ResultVo allNoticeByPage(int start, int size)
    {
        int startNotice= (start - 1) * size;
        List<Notice> pageNotice = noticeDao.selectNoticeByPage(startNotice, size);
        int totalNotice = noticeDao.countNotice();
        Map<Integer, List<Notice>> map = new HashMap<>();
        map.put(totalNotice, pageNotice);
        return ResultVo.success(map);
    }
}
