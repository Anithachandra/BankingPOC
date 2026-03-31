package com.example.dto;


public class AccountDTO {

    private Long accountIdOfSender;
    private Long sendingAmount;
    private String accountNumofReceiver;

//    public AccountDTO(Long accountId, Long availableBalance) {
//        this.accountId = accountId;
//        this.availableBalance = availableBalance;
//    }


    public Long getAccountIdOfSender() {
        return accountIdOfSender;
    }

    public void setAccountIdOfSender(Long accountIdOfSender) {
        this.accountIdOfSender = accountIdOfSender;
    }

    public Long getSendingAmount() {
        return sendingAmount;
    }

    public void setSendingAmount(Long sendingAmount) {
        this.sendingAmount = sendingAmount;
    }

    public String getAccountNumofReceiver() {
        return accountNumofReceiver;
    }

    public void setAccountNumofReceiver(String accountNumofReceiver) {
        this.accountNumofReceiver = accountNumofReceiver;
    }
}
