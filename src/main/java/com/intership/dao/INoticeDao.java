package com.intership.dao;

import com.intership.pojo.entity.Notice;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface INoticeDao
{
    // 查询所有公告
    List<Notice> allNotice();

    // 新增公告
    int insertNotice(@Param("notice") Notice notice);

    // 删除公告
    void deleteNoticeById(@Param("id") Long id);

    //查询所有公告数量
    int countNotice();

    //分页展示公告
    List<Notice> selectNoticeByPage(@Param("start") int start,@Param("size") int size);
}
