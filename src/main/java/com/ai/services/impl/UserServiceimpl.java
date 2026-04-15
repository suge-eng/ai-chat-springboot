package com.ai.services.impl;

import com.ai.entity.User;
import com.ai.mapper.UserMapper;
import com.ai.services.UserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class UserServiceimpl extends ServiceImpl<UserMapper, User> implements UserService {
}
