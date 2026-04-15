package com.ai; // 包名，必须是你的根包

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 项目启动类
 * SpringBoot项目的入口，必须放在根包下
 */
@SpringBootApplication  // 核心注解：标记这是SpringBoot应用，自动扫描同级及子包
@MapperScan("com.ai.mapper")  // 扫描Mapper接口所在的包，让MyBatis能找到
public class AiChatApplication {
    public static void main(String[] args) {
        // 启动SpringBoot项目
        SpringApplication.run(AiChatApplication.class, args);
    }
}
