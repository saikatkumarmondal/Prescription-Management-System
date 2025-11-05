package com.prescription.controller;

import com.prescription.entity.User;
import com.prescription.services.impl.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired
    private UserServiceImpl userService;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user, Model model) {
        try {
            userService.loadUserByUsername(user.getUsername());
            model.addAttribute("error", "Username already exists");
            return "register";
        } catch (Exception e) {
            userService.save(user);
            return "redirect:/login";
        }
    }
}
