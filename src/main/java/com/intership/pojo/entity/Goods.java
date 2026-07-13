package com.intership.pojo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Goods implements Serializable
{
    private Long id;
    private String goodsName;
    private String goodsType;
    private String goodsTag;
    private BigDecimal price;
    private String image;
    private Integer status;
    private LocalDateTime createTime;
}
