package com.intership.controller.admin;

import com.intership.pojo.entity.Notice;
import com.intership.pojo.vo.ResultVo;
import com.intership.service.INoticeService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/notice")
public class AdminNoticeController
{
    @Resource
    private INoticeService noticeService;

    // 公告列表
    @GetMapping("/list")
    public ResultVo list()
    {
        return ResultVo.success(noticeService.allNotice());
    }

    // 发布公告
    @PostMapping("/addNotice")
    public ResultVo addNotice(@RequestBody Notice notice)
    {
        noticeService.addNotice(notice);
        return ResultVo.success("发布成功");
    }

    // 删除公告
    @DeleteMapping("/delete")
    public ResultVo delete(@RequestParam("id") Long id)
    {
        noticeService.deleteNoticeById(id);
        return ResultVo.success("删除成功");
    }

    //管理员分页查询所有公告
    @GetMapping("/page")
    public ResultVo page(@RequestParam("start") int start, @RequestParam("size") int size)
    {
        return noticeService.allNoticeByPage(start, size);
    }
}
