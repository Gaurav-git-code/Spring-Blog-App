package com.darknightcoder.blogging.controller;

import com.darknightcoder.blogging.payload.JwtAuthResponse;
import com.darknightcoder.blogging.payload.LoginDto;
import com.darknightcoder.blogging.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    //Build login rest api
    @PostMapping("/login")
    public ResponseEntity<JwtAuthResponse> login (@RequestBody LoginDto loginDto) {
        System.out.println(loginDto.getPassword());
        String token = authService.login(loginDto);
        System.out.println("token: " + token);

        JwtAuthResponse jwtAuthResponse = new JwtAuthResponse();
        jwtAuthResponse.setAccessToken(token);
        return ResponseEntity.ok(jwtAuthResponse);
    }
}
