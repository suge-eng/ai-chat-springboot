package com.ai.controller;

import com.ai.common.R;
import com.ai.entity.Chat;
import com.ai.entity.User;
import com.ai.services.ChatService;
import com.ai.util.AiUtil;
import com.ai.util.JwtUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/chat")
@CrossOrigin
public class ChatController {

    @Autowired
    private ChatService chatService;

    @Autowired
    private com.ai.services.UserService userService;

    // 发送消息给 AI
    @PostMapping("/send")
    public R<Chat> send(@RequestBody Map<String, String> params,
                        @RequestHeader("token") String token) {

        // 1. 解析 token 拿到用户
        String username = JwtUtil.getUsernameFromToken(token);
        User user = userService.getOne(new LambdaQueryWrapper<User>().eq(User::getName, username));

        // 2. 用户发的内容
        String content = params.get("content");

        // 3. 调用 AI
        String reply = AiUtil.chat(content);

        // 4. 保存记录
        Chat chat = new Chat();
        chat.setUserId(user.getId());
        chat.setContent(content);
        chat.setReply(reply);
        chatService.save(chat);

        return R.success(chat);
    }

    // 查询历史记录
    @GetMapping("/history")
    public R<List<Chat>> history(@RequestHeader("token") String token) {
        String username = JwtUtil.getUsernameFromToken(token);
        User user = userService.getOne(new LambdaQueryWrapper<User>().eq(User::getName, username));

        List<Chat> list = chatService.list(
                new LambdaQueryWrapper<Chat>().eq(Chat::getUserId, user.getId())
        );
        return R.success(list);
    }
}