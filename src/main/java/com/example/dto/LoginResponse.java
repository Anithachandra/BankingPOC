package com.example.dto;

import com.example.entity.Accounts;
import com.example.entity.Users;

import java.time.Instant;

public class LoginResponse {
   private Users user;
   private Integer sessionId;
   private Accounts accountDetails;

    public LoginResponse(Users user, Integer sessionId, Accounts accountDetails ) {
        this.user = user;
        this.sessionId = sessionId;
        this.accountDetails = accountDetails;
    }

    public Users getUser() {
        return user;
    }

    public void setUser(Users user) {
        this.user = user;
    }

    public Integer getSessionId() {
        return sessionId;
    }

    public void setSessionId(Integer sessionId) {
        this.sessionId = sessionId;
    }

    public Accounts getAccountDetails() {
        return accountDetails;
    }

    public void setAccountDetails(Accounts accountDetails) {
        this.accountDetails = accountDetails;
    }
}
