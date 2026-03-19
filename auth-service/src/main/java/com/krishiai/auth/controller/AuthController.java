package com.krishiai.auth.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.krishiai.auth.dto.*;
import com.krishiai.auth.service.AuthService;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService service;

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest req){
        service.register(req);
        return "User Registered";
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest req){
        return service.login(req);
    }
}