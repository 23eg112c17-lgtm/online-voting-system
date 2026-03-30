package com.voting.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    // Home page
    @GetMapping("/")
    public String home() {
        return "index";
    }

    // Login page
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // Register page
    @GetMapping("/register")
    public String register() {
        return "register";
    }

    // After clicking Register button
    @GetMapping("/registered")
    public String registered() {
        return "registered";
    }

    // Age checking for login flow
    @GetMapping("/checkAge")
    public String checkAge(@RequestParam int age) {

        if (age >= 18) {
            return "eligible";
        } else {
            return "noteligible";
        }

    }

    // Candidates page
    @GetMapping("/candidates")
    public String candidates() {
        return "candidates";
    }

    // Result page
    @GetMapping("/result")
    public String result() {
        return "result";
    }

}