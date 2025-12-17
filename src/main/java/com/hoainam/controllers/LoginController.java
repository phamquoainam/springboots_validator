package com.hoainam.controllers;

import com.hoainam.entity.User;
import com.hoainam.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @Autowired private UserRepository userRepo;

    @GetMapping("/login")
    public String loginPage() {
        return "login"; // Trả về view login.html
    }

    @PostMapping("/login")
    public String handleLogin(@RequestParam String email, 
                              @RequestParam String password, 
                              HttpSession session) {
        // 1. Tìm user trong DB (Password nên mã hóa, ở đây demo so sánh chuỗi thô)
        // Bạn cần tự viết hàm findByEmail trong UserRepository nhé
        User user = userRepo.findByEmail(email).orElse(null);

        if (user != null && user.getPassword().equals(password)) {
            // 2. Lưu thông tin vào Session
            session.setAttribute("currentUser", user);

            // 3. Phân quyền chuyển hướng
            if ("ADMIN".equalsIgnoreCase(user.getRole())) {
                return "redirect:/admin/dashboard";
            } else {
                return "redirect:/";
            }
        }
        return "redirect:/login?error=true";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); // Xóa session
        return "redirect:/login";
    }
}