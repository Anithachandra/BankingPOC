package com.example.service;

import com.example.dto.LoginResponse;
import com.example.entity.Accounts;
import com.example.entity.Sessions;
import com.example.entity.Users;
import com.example.exception.LoginFailedException;
import com.example.repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.Date;

@Service
public class LoginService {

    @Autowired
    private UsersRepository usersRepo;

    @Autowired
    private SessionService sessionService;

    @Autowired
    private AccountService accountService;

    public LoginResponse authenticate(String email, String password) {

        Users user = usersRepo.findUsersByEmailAndPassword(email, password);
        if (user != null) {
          Sessions session= sessionService.loginAndClosePrevious(user);

        Accounts account = accountService.getAccountDetails(user.getId());

          return new LoginResponse(user,session.getId(), account);
        }
        throw new LoginFailedException("Login failed. Please check your email/password.");
    }

}


