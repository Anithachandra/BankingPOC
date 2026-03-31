package com.example.service;


import com.example.entity.Accounts;
import com.example.entity.Transactions;
import com.example.repository.TransactionRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Transactional
@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepo;

    public void saveTransaction(Accounts sender, Accounts receiver, Long amount,String type)
    {
        Transactions transaction=new Transactions();

        transaction.setReceiver(receiver);
        transaction.setSender(sender);
        transaction.setAmount(amount);
        transaction.setType(type);

        transactionRepo.save(transaction);
    }
}
