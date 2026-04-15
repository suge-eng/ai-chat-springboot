package com.ai.controller;


import com.ai.common.R;
import com.ai.entity.User;

import com.ai.services.UserService;


import com.ai.util.JwtUtil;
import com.ai.util.MD5Util;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

import static net.sf.jsqlparser.util.validation.metadata.NamedObject.user;

@RestController
@RequestMapping("/user")
@CrossOrigin
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/list")
    public R<List<User>> list(@RequestHeader("token") String token) {
        // 拿到当前登录用户
        String loginUsername = JwtUtil.getUsernameFromToken(token);
        User loginUser = userService.getOne(new LambdaQueryWrapper<User>().eq(User::getName, loginUsername));

        // 如果是管理员 → 返回所有
        if ("admin".equals(loginUser.getRole())) {
            return R.success(userService.list());
        }

        // 如果是普通用户 → 只返回自己
        List<User> list = new ArrayList<>();
        list.add(loginUser);
        return R.success(list);

    }


    @PostMapping("/add")  // 标记这是POST请求，路径为/add
    public R<Boolean> add(@RequestBody User user) {  // @RequestBody把前端传来的JSON转为Crop对象

        // 👇 只加这一行！密码就加密了！
        String md5Password = MD5Util.md5(user.getPassword());

        // 把加密后的密码 set 回去
        user.setPassword(md5Password);
        return R.success(userService.save(user));
    }

    /**
     * 修改作物
     * 请求方式：PUT
     * 请求地址：/crop/update
     * 请求体：JSON格式的Crop对象（必须带id）
     */
    @PutMapping("/update")  // 标记这是PUT请求，路径为/update
    public R<Boolean> update(@RequestBody User user) {
        // 调用Service的updateById方法，根据id修改数据
        boolean update = userService.updateById(user);
        return R.success(update);
    }

    /**
     * 删除作物
     * 请求方式：DELETE
     * 请求地址：/crop/delete/{id}
     * 路径变量：id为要删除的作物ID
     */
    @DeleteMapping("/delete/{id}")  // 标记这是DELETE请求，路径为/delete/{id}
    public R<Boolean> delete(@PathVariable Integer id,
                             @RequestHeader("token") String token) {  // @PathVariable获取路径中的id参数
        // 1. 解析token拿到当前登录用户
        String username = JwtUtil.getUsernameFromToken(token);
        User loginUser = userService.getOne(new LambdaQueryWrapper<User>().eq(User::getName, username));

        // 2. 只有 admin 能删
        if (!"admin".equals(loginUser.getRole())) {
            return R.fail("无权限，只有管理员可删除");
        }
        // 调用Service的removeById方法，根据id删除数据
        boolean delete = userService.removeById(id);
        return R.success(delete);
    }
    @PostMapping("/login")
    public R<String> login(@RequestBody User user) {
        // 根据用户名查数据库
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getName, user.getName());
        User dbUser = userService.getOne(wrapper);

        if (dbUser == null) {
            return R.fail( "账号不存在");
        }
        // 👇 只改这一行！把前端传的密码加密后再对比！
        String inputPassword = MD5Util.md5(user.getPassword());
        if (!dbUser.getPassword().equals(inputPassword)) {
            return R.fail( "密码错误");
        }
        // 生成 Token
        String token = JwtUtil.generateToken(dbUser.getName());

        // 返回 Token
        return R.success("登录成功", token);
    }
}
