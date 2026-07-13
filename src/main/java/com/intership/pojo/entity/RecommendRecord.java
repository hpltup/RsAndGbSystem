package com.intership.pojo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecommendRecord implements Serializable
{
    private Long id;
    private String userId;
    private String bizType;
    private String bizId;
    private String reason;
    private Integer score;
    private Date createTime;
}
