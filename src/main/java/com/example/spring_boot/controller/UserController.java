package com.example.spring_boot.controller;

import com.example.spring_boot.model.User;
import com.example.spring_boot.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userService.createUser(user);
    }

    @PostMapping("/login")
    public String login(@RequestParam String userCode, @RequestParam String password) {
        return userService.login(userCode, password) ? "Login success" : "Login failed";
    }

    @PostMapping("/change-password")
    public String changePassword(@RequestParam String userCode,
                                 @RequestParam String oldPassword,
                                 @RequestParam String newPassword) {
        return userService.changePassword(userCode, oldPassword, newPassword)
                ? "Password changed"
                : "Failed to change password";
    }
}
