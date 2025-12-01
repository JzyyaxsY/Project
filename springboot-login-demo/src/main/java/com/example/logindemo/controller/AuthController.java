package com.example.logindemo.controller;

import com.example.logindemo.model.User;
import com.example.logindemo.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping({"/", "/login"})
    public String loginPage() {
        return "login";
    }





    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {
        User user = userRepository.findByUsernameAndPassword(username, password);
        if (user != null) {
            session.setAttribute("user", user); // 保存登录状态
            model.addAttribute("user", user.getUsername());
            return "welcome";
        } else {
            model.addAttribute("error", "Incorrect username or password");
            return "login";
        }
    }


    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String username,
                           @RequestParam String password,
                           Model model) {
        if (userRepository.findByUsername(username) != null) {
            model.addAttribute("error", "There is already a user with username " + username);
            return "register";
        }
        userRepository.save(new User(username, password));
        model.addAttribute("msg", "Login Successful");
        return "login";
    }

    @GetMapping("/welcome")
    public String welcomePage() {
        // 可选：传递消息给 welcome 页面
        return "welcome"; // 返回 welcome.html
    }

}


