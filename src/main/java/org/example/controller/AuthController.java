package org.example.controller;

import org.example.dto.LoginRequest;
import org.example.security.JwtUtil;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtUtil jwtUtil = new JwtUtil();

    @PostMapping("/login")
    public String login(
            @RequestBody LoginRequest request) {

        if("admin".equals(request.getUsername())
                && "admin123".equals(request.getPassword())) {

            return jwtUtil.generateToken(
                    request.getUsername());
        }

        return "Invalid Credentials";
    }
}