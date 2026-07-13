package com.intership.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.intership.pojo.entity.Carpool;
import jakarta.websocket.EncodeException;
import jakarta.websocket.Encoder;
import jakarta.websocket.EndpointConfig;

// 实现Text编码器
public class CarpoolEncoder implements Encoder.Text<Carpool>
{

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    // 核心：将Activity序列化为JSON字符串
    @Override
    public String encode(Carpool activity) throws EncodeException
    {
        try
        {
            return OBJECT_MAPPER.writeValueAsString(activity);
        }
        catch (Exception e)
        {
            throw new EncodeException(activity, "Failed to encode Activity to JSON", e);
        }
    }

    @Override
    public void init(EndpointConfig endpointConfig)
    {
        // 初始化逻辑
    }

    @Override
    public void destroy()
    {
        // 销毁逻辑
    }
}