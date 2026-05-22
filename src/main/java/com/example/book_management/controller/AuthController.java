package com.example.book_management.controller;

import com.example.book_management.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {
    @Autowired
    private UserService userService;

    // ユーザ作成画面表示
    @GetMapping("/register")
    public String registerForm() {
        return "register";
    }

    // ユーザ作成処理
    @PostMapping("/register")
    public String registerUser(@RequestParam String username, 
                               @RequestParam String password,
                               @RequestParam String role,
                               Model model) {
        try {
            // ここでデータベースへの登録処理を1回だけ行います
            userService.registerUser(username, password, role);
        } catch (RuntimeException e) {
            // 重複エラーなどが発生した場合は、元の登録画面に戻してエラーメッセージを表示します
            model.addAttribute("error", e.getMessage());
            return "register";
        }

        // 登録が正常に完了したら、自動的にログイン画面へリダイレクトします
        return "redirect:/login";
    }

    // ログイン画面表示
    @GetMapping("/login")
    public String loginForm() {
        return "login";
    }
}