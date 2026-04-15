package com.ai.entity;

import java.util.Date;
import lombok.Data; // 正确的lombok.Data导包（注意首字母大写！）
import com.baomidou.mybatisplus.annotation.TableName; // MyBatis-Plus的TableName导包

@Data
@TableName("chat")
public class Chat {
    private Integer id;
    private Integer userId;
    private String content;
    private String reply;
    private Date createTime;
}