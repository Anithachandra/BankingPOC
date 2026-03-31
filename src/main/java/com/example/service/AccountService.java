package com.example.service;

import com.example.entity.Accounts;
import com.example.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepo;

    @Autowired
    private TransactionService transactionService;


 public Accounts getAccountDetails( Integer userId)
 {
    Accounts accounts = accountRepo.findByUserId(userId);
    return accounts;
 }

    public void checkAndupdateBalance(Accounts accountOfReceiver,Long amount, Long accountIdOfSender,boolean forOthers) {
        Optional<Accounts> accounts = accountRepo.findById(accountIdOfSender);
        if(accounts.isPresent())
        {
            if(forOthers) {
                Accounts account=accounts.get();
                    Long totalAmount = account.getAvailableBalance()-amount;
                    account.setAvailableBalance(totalAmount);
                    accountRepo.save(account);
                    transactionService.saveTransaction(account,accountOfReceiver,amount,"Debited");
            }
            else{
                Accounts account = accounts.get();
                Long totalAmount = amount + account.getAvailableBalance();
                account.setAvailableBalance(totalAmount);
                accountRepo.save(account);
                transactionService.saveTransaction(account,account,amount,"Credited");

            }
        }

    }

    public void updateBalanceOfSenderAndReceiver(String accountNumberOfReceiver, Long sendingAmount) {
       Accounts account=checkAccountNum(accountNumberOfReceiver);

        Long totalAmount=sendingAmount+account.getAvailableBalance();
        account.setAvailableBalance(totalAmount);
        accountRepo.save(account);
    }

    public Accounts checkAccountNum(String accountNumberOfReceiver) {
        Optional<Accounts> account=accountRepo.findByAccountNum(accountNumberOfReceiver);
        if(account.isPresent())
        {
            return account.get();
        }
        return null;
    }

    public boolean checkBalance(Long sendingAmount, Long accountIdOfSender) {

        Optional<Accounts> accounts=accountRepo.findById(accountIdOfSender);
        if(accounts.isPresent())
        {
            Accounts account=accounts.get();
            if(account.getAvailableBalance()>sendingAmount)
            {
                return true;
            }
            return false;
        }
        return false;
    }
}
