package com.example.controller;


import com.example.dto.LoginDTO;
import com.example.dto.LoginResponse;
import com.example.entity.Sessions;
import com.example.entity.Users;
import com.example.service.LoginService;
import com.example.service.SessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.Instant;
import java.util.Date;
import java.util.Map;

@Controller
public class LoginController {

    @Autowired
    private LoginService loginService;

    @Autowired
    private SessionService sessionService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginDTO dto) {
        LoginResponse response=loginService.authenticate(dto.getEmail(),dto.getPassword());

        return ResponseEntity.ok(response);
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestBody Map<String, Integer> body) {

        Integer userId = body.get("userId");
        Integer sessionId = body.get("sessionId"); // optional

        if (userId == null) {
            return ResponseEntity.badRequest().body("userId is required");
        }

        var result = sessionService.logout(userId, sessionId);

        if (result.isEmpty()) {
            return ResponseEntity.status(404).body("No active session found");
        }

        return ResponseEntity.ok("Logout successful");
    }

}
