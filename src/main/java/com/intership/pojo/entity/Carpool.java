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
public class Carpool implements Serializable
{
    private Long id;
    private String carNo;
    private String userId;
    private String carType;
    private String startPoint;
    private String startLng;
    private String startLat;
    private String endPoint;
    private String endLng;
    private String endLat;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime departureTime;
    private Integer maxNum;
    private Integer currentNum;
    private Integer status;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime  createTime;
    private Integer checkStatus;
    private BigDecimal price;
    private BigDecimal distance;
}
