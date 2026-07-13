package com.intership.pojo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DictData implements Serializable
{
    private Long id;
    private String dictType;
    private String dictCode;
    private String dictLabel;
    private Integer sort;
}