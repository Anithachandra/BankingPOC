package com.example.service;


import com.example.entity.Accounts;
import com.example.entity.Users;
import com.example.exception.AadharNumberAlreadyExistsException;
import com.example.exception.EmailAlreadyExistsException;
import com.example.exception.MobileNumberAlreadyExistsException;
import com.example.repository.AccountRepository;
import com.example.repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class RegisterService {

    @Autowired
    private UsersRepository usersRepo;

    @Autowired
    private AccountRepository accountRepo;

    public void userdetails(Users user) {

        if(usersRepo.existsByEmail(user.getEmail()))
        {
            throw new EmailAlreadyExistsException("Email Already Exists");
        }
        if(usersRepo.existsByAadharNumber(user.getAadharNumber()) ){
            throw new AadharNumberAlreadyExistsException("AadharNumber Already Exists");
        }
        if(usersRepo.existsByMobileNo(user.getMobileNo()))
        {
            throw new MobileNumberAlreadyExistsException("MobileNumber Already Exists");
        }
        Users u=new Users();
        u.setFullName(user.getFullName());
        u.setDob(user.getDob());
        u.setEmail(user.getEmail());
        u.setAadharNumber(user.getAadharNumber());
        u.setMobileNo(user.getMobileNo());
        u.setPassword(user.getPassword());

        usersRepo.save(u);

        Accounts account = new Accounts();
        account.setUser(u);
        account.setStatus("ACTIVE");
        account.setAvailableBalance(0L);
        account.setCreatedAt(Instant.now());

        accountRepo.save(account);
        System.out.println("Saved accountNum: " + account.getAccountNum());
    }
}

