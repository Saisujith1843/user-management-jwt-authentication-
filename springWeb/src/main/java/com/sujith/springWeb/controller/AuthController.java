package com.sujith.springWeb.controller;

import com.sujith.springWeb.model.User;

import com.sujith.springWeb.security.JwtUtil;
import com.sujith.springWeb.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;


    public AuthController(JwtUtil jwtUtil, AuthService authService) {
        this.authService = authService;
    }



    @PostMapping("/signup")
    public String signup(@RequestBody User user){
        return authService.signup(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody User user){
        return authService.login(user);
    }
}
