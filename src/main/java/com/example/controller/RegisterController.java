package com.example.controller;

import com.example.dto.RegisterDTO;
import com.example.entity.Users;
import com.example.service.RegisterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "http://localhost:8000", allowCredentials = "true")
@RestController
public class RegisterController {

        @Autowired
        private final RegisterService registerService;

        public RegisterController(RegisterService registerService) {
            this.registerService = registerService;
        }

        @PostMapping("/register")
        public ResponseEntity<?> register(@RequestBody RegisterDTO dto) {

                Users user = new Users(
                        dto.getFullName(),
                        dto.getEmail(),
                        dto.getPassword(),
                        dto.getAadharNumber(),
                        dto.getMobileNo(),
                        dto.getDob()
                );

                registerService.userdetails(user);
                return ResponseEntity.ok("Registered");
        }
    }


