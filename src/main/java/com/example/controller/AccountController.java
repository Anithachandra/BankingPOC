package com.example.controller;

import com.example.dto.AccountDTO;
import com.example.entity.Accounts;
import com.example.exception.AccountDoesNotExistsException;
import com.example.exception.AvailableBalanceIsLowException;
import com.example.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class AccountController {

    @Autowired
    private AccountService accountService;

    @PostMapping("/accountDetails")
    Accounts getAccountDetails(@RequestBody Integer userId)
    {
        Accounts account=accountService.getAccountDetails(userId);
        return account;
    }

    @PostMapping("/addMoney")
    public ResponseEntity<?> addMoney(@RequestBody AccountDTO accountDto) {

        Long accountIdOfSender=accountDto.getAccountIdOfSender();
        String accountNumberOfReceiver=accountDto.getAccountNumofReceiver();
        Long sendingAmount=accountDto.getSendingAmount();
        boolean forOthers=true;

        if(accountIdOfSender!=null &&  accountNumberOfReceiver!=null && sendingAmount!=null) {
            Accounts accountOfReceiver=accountService.checkAccountNum(accountNumberOfReceiver);
            if(accountOfReceiver==null)
            {
                throw new AccountDoesNotExistsException("Account Does Not Exists");
            }
            if(!accountService.checkBalance(sendingAmount,accountIdOfSender))
            {
                throw new AvailableBalanceIsLowException("Available Balance is Low");
            }
            accountService.checkAndupdateBalance(accountOfReceiver,sendingAmount,accountIdOfSender,forOthers);
            accountService.updateBalanceOfSenderAndReceiver(accountNumberOfReceiver,sendingAmount);
        }
        else {
            accountService.checkAndupdateBalance(null, sendingAmount, accountIdOfSender, !forOthers);
        }
        return ResponseEntity.ok().build();
    }

}