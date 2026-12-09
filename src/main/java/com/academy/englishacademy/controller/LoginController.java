package com.academy.englishacademy.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/")
    public String home() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboard(
            org.springframework.security.core.Authentication authentication) {

        if (authentication == null) {
            return "redirect:/login";
        }

        String role = authentication.getAuthorities()
                .iterator()
                .next()
                .getAuthority();

        if (role.equals("ROLE_OWNER")) {
            return "redirect:/owner/dashboard";
        }

        if (role.equals("ROLE_TEACHER")) {
            return "redirect:/teacher/dashboard";
        }

        if (role.equals("ROLE_STUDENT")) {
            return "redirect:/student/dashboard";
        }

        return "redirect:/login?error";
    }
}