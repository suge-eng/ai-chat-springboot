package com.ai.util;


import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;
import java.util.HashMap;
import java.util.Map;

/**
 * 通义千问AI聊天工具类
 */
public class AiUtil {

    // 👇 这里替换成你自己的通义千问API Key！！！
    private static final String API_KEY = "sk-34fbbe6fb8c94c41adb9990396b6c636";

    // 通义千问API地址（固定不变）
    private static final String API_URL = "https://dashscope.aliyuncs.com/api/v1/services/aigc/text-generation/generation";

    /**
     * 调用通义千问大模型，获取AI回复
     * @param prompt 用户输入的问题
     * @return AI的回复内容
     */
    public static String chat(String prompt) {
        try {
            // 1. 创建RestTemplate，用于发送HTTP请求
            RestTemplate restTemplate = new RestTemplate();

            // 2. 设置请求头：指定JSON格式、携带API Key
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("Authorization", "Bearer " + API_KEY);

            // 3. 构造请求体：指定模型、用户消息
            Map<String, Object> body = new HashMap<>();
            body.put("model", "qwen-turbo"); // 用免费的qwen-turbo模型
            body.put("input", Map.of(
                    "messages", new Object[]{
                            Map.of("role", "user", "content", prompt)
                    }
            ));

            // 4. 封装请求
            HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);

            // 5. 发送POST请求，调用通义千问API
            ResponseEntity<Map> response = restTemplate.exchange(
                    API_URL,
                    HttpMethod.POST,
                    request,
                    Map.class
            );

            // 6. 解析AI返回的结果
            Map<String, Object> responseBody = response.getBody();
            if (responseBody == null || !responseBody.containsKey("output")) {
                return "AI服务暂时不可用，请稍后再试~";
            }

            Map<String, Object> output = (Map) responseBody.get("output");
            return output.get("text").toString();

        } catch (Exception e) {
            // 捕获异常，返回友好提示
            e.printStackTrace();
            return "AI开小差了，出错信息：" + e.getMessage();
        }
    }
}