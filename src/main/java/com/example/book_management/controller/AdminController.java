package com.example.book_management.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {
    
    @GetMapping("/dashboard")
    public String adminDashboard() {
        // src/main/resources/templates/admin/dashboard.html を表示しなさいという指示
        return "admin/dashboard";
    }
}