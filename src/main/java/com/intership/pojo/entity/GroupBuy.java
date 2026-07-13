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
public class GroupBuy implements Serializable
{
    private Long id;
    private String groupNo;
    private String userId;
    private String goodsId;
    private String goodsName;
    private String goodsType;
    private String goodsTag;
    private Integer targetNum;
    private Integer currentNum;
    private BigDecimal totalPrice;
    private BigDecimal singlePrice;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createTime;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime endTime;
    private Integer status;
    private Integer checkStatus;
}
