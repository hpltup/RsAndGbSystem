package com.intership.pojo.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderInfo implements Serializable
{
    private Long id;
    private String orderNo;
    private String userId;
    private int bizType;
    private String bizId;
    private BigDecimal price;
    private Integer targetPayNum;
    private Integer payNum;
    private Integer payType;
    private Integer payStatus;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createTime;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime  payTime;
}