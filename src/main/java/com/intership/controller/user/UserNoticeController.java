package com.intership.controller.user;

import com.intership.pojo.vo.ResultVo;
import com.intership.service.INoticeService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user/notice")
public class UserNoticeController
{
    @Resource
    private INoticeService noticeService;

    @GetMapping("/allNotice")
    public ResultVo allNotice()
    {
        return ResultVo.success(noticeService.allNotice());
    }
}
