package com.intership.pojo.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResultVo<T>
{
    private Integer code; // 响应码：200成功，500失败
    private String msg;   // 响应信息
    private T data;       // 响应数据

    // 成功
    public static <T> ResultVo<T> success(T data)
    {
        return new ResultVo<>(200, "操作成功", data);
    }

    // 失败
    public static <T> ResultVo<T> error(String msg)
    {
        return new ResultVo<>(500, msg, null);
    }
}