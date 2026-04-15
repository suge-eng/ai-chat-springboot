package com.ai.services.impl;

import com.ai.entity.Chat;
import com.ai.mapper.ChatMapper;
import com.ai.services.ChatService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class ChatServiceImpl extends ServiceImpl<ChatMapper, Chat> implements ChatService {}