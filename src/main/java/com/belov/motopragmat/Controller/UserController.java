package com.example.myapplication.controllers;

import com.belov.motopragmat.Model.User;
import com.belov.motopragmat.Service.UserService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/profile")
    public String userProfile(@AuthenticationPrincipal UserDetails currentUser, Model model) {
        User user = userService.findByEmail(currentUser.getUsername());
        model.addAttribute("user", user);
        return "user/profile";
    }

    @PostMapping("/update")
    public String updateUserProfile(@AuthenticationPrincipal UserDetails currentUser,
                                    @ModelAttribute User updatedUser) {
        User user = userService.findByEmail(currentUser.getUsername());
        user.setPhone(updatedUser.getPhone());
        userService.saveUser(user);
        return "redirect:/user/profile";
    }
}
