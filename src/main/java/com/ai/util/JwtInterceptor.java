package com.ai.util;

import org.springframework.web.servlet.HandlerInterceptor;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class JwtInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if (request.getMethod().equals("OPTIONS")) {
            return true;
        }

        // 1. 从请求头获取 token
        String token = request.getHeader("token");

        // 2. 如果没有 token → 拦截
        if (token == null || token.isEmpty()) {
            response.setStatus(401);
            response.getWriter().write("请先登录");
            return false;
        }

        // 3. 解析 token（失败就拦截）
        try {
            JwtUtil.getUsernameFromToken(token);
        } catch (Exception e) {
            response.setStatus(401);
            response.getWriter().write("token无效或已过期");
            return false;
        }

        // 4. 验证成功 → 放行
        return true;
    }
}