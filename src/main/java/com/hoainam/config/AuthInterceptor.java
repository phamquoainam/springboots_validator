package com.hoainam.config;

import com.hoainam.entity.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("currentUser");

        String uri = request.getRequestURI();

        // 1. Nếu chưa đăng nhập -> Đẩy về login
        if (user == null) {
            response.sendRedirect("/login");
            return false;
        }

        // 2. Nếu truy cập trang Admin mà không phải ADMIN -> Đẩy về login hoặc trang lỗi
        if (uri.startsWith("/admin") && !"ADMIN".equalsIgnoreCase(user.getRole())) {
            response.sendRedirect("/login?error=unauthorized"); // Hoặc trang 403
            return false;
        }

        // Cho phép đi tiếp
        return true;
    }
}