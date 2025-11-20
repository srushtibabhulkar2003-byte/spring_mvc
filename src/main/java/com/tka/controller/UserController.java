package com.tka.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


import com.tka.entity.User;
import com.tka.service.UserService;

@Controller
public class UserController {

    @Autowired
    private UserService service;

    @RequestMapping("/")
    public String loginPage() {
        return "login";
    }

    @RequestMapping("/register")
    public String registerPage() {
        return "register";
    }

    @RequestMapping("/login-user")
    public String loginUser(@RequestParam String username,
                            @RequestParam String password,
                            Model model) {

        User dbUser = service.loginUser(username, password);

        if (dbUser != null) {
            return "home";
        } else {
            model.addAttribute("message", "Invalid credentials");
            return "login";
        }
    }
}
