package com.portfolio.subhashissahu.controller;

import java.util.Map;

import org.apache.tomcat.util.http.parser.Authorization;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.header.Header;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.portfolio.subhashissahu.DTO.LoginRequest;
import com.portfolio.subhashissahu.config.JwtUtil;

@RestController
@RequestMapping("/api/admin")
public class AdminAuthController {

    private final JwtUtil jwtUtil;

    public AdminAuthController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Value("${admin.username}")
    private String adminUsername;

    @Value("${admin.password}")
    private String adminPassword;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {

        // HARD-CODED admin (for now)
        if (adminUsername.equals(req.getUserName()) &&
                adminPassword.equals(req.getPassword())) {

            String token = jwtUtil.generateToken("admin");
            return ResponseEntity.ok(Map.of("token", token));
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body("Invalid credentials");
    }

    @GetMapping("/me")
    public ResponseEntity<String> checkAdmin(Authentication authentication) {

        if (authentication != null
                && authentication.isAuthenticated()
                && "admin".equals(authentication.getName())) {

            return ResponseEntity.ok("Check Successfully");
        }

        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body("Unauthorized");
    }
}
