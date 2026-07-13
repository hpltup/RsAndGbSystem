package com.intership.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.*;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class AIUtil
{
    // 正则表达式：匹配字符串中的数字（支持整数/小数）
    private static final Pattern NUMBER_PATTERN = Pattern.compile("\\d+(\\.\\d+)?");

    public static BigDecimal getCarpoolPrice(String startPlace, String endPlace, BigDecimal distance) throws IOException
    {
        OkHttpClient client = new OkHttpClient.Builder()
                .connectTimeout(20, TimeUnit.SECONDS)
                .writeTimeout(20, TimeUnit.SECONDS)
                .readTimeout(20, TimeUnit.SECONDS)
                .build();

        String content = "请帮我计算从" + startPlace + "到" + endPlace + "的拼车价格，距离为" + distance + "公里，请基于市场价给出一个合理的价格";

        ObjectMapper mapper = new ObjectMapper();
        Map<String, String> messages = new HashMap<>(8);
        messages.put("role", "user");
        messages.put("content", content);
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", "doubao-1-5-pro-32k-250115");
        requestBody.put("messages", Collections.singletonList(messages));
        requestBody.put("temperature", 0.3);
        requestBody.put("max_tokens", 500);// 限制返回长度
        requestBody.put("stream", false);

        String jsonBody = mapper.writeValueAsString(requestBody);
        MediaType JSON = MediaType.get("application/json; charset=utf-8");
        RequestBody body = RequestBody.create(JSON, jsonBody);
        Request request = new Request.Builder()
                .url("URL")
                .addHeader("Authorization", "Bearer API_KEY")
                .addHeader("Content-Type", "application/json")
                .post(body)
                .build();
        try (Response response = client.newCall(request).execute())
        {
            // 1. 读取响应体的JSON字符串
            String responseJson = response.body().string();

            // 2. 解析JSON，提取choices[0].message.content的值（如"25元"）
            JsonNode rootNode = mapper.readTree(responseJson);
            String priceStr = rootNode.path("choices")
                    .path(0)
                    .path("message")
                    .path("content")
                    .asText();

            // 3. 从字符串中提取数字（如从"25元"提取"25"）
            String numberStr = extractNumber(priceStr);
            if (numberStr == null || numberStr.isEmpty())
            {
                throw new IllegalArgumentException("未从响应内容中提取到有效数字：" + priceStr);
            }

            // 4. 转换为BigDecimal
            return new BigDecimal(numberStr);
        }
    }

    private static String extractNumber(String input)
    {
        if (input == null || input.isEmpty())
        {
            return null;
        }
        Matcher matcher = NUMBER_PATTERN.matcher(input);
        if (matcher.find())
        {
            return matcher.group();
        }
        return null;
    }
}
