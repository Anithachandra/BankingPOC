package com.example.entity;

import jakarta.persistence.*;

import java.time.Instant;
import java.time.LocalDate;
import java.util.Date;

@Entity
@Table(name = "transactions")
public class Transactions {

    @Id
    @SequenceGenerator(name = "transactionIdSeqGen", sequenceName = "transaction_id_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "transactionIdSeqGen")
    private Integer id;

    @Column(name = "status", nullable = false)
    private String status;

    @Column(name = "transactionId", nullable = false, unique = true)
    private String transactionId;

    @Column(name = "amount", nullable = false)
    private Long amount;

    @Column(name = "transactionDateAndTime", nullable = false)
    private Instant transactionDateAndTime;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "sender_account_id", nullable = false)
    private Accounts sender;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "receiver_account_id", nullable = false)
    private Accounts receiver;

    @Column(name="type",nullable=false)
    private String type;

    public Integer getId(){
        return id;
    }
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public Long getAmount() {
        return amount;
    }

    public void setAmount(Long amount) {
        this.amount = amount;
    }

    public Instant getTransactionDateAndTime() {
        return transactionDateAndTime;
    }

    public void setTransactionDateAndTime(Instant transactionDateAndTime) {
        this.transactionDateAndTime = transactionDateAndTime;
    }

    public Accounts getSender() {
        return sender;
    }

    public void setSender(Accounts sender) {
        this.sender = sender;
    }

    public Accounts getReceiver() {
        return receiver;
    }

    public void setReceiver(Accounts receiver) {
        this.receiver = receiver;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @PrePersist
    private void prePersist() {
        if (this.transactionId == null) {
            String prefix = "";
            String year = String.valueOf(java.time.ZonedDateTime.now(java.time.ZoneOffset.UTC).getYear());
            this.transactionId = prefix + year + zeroPad(this.id, 10);
        }

        if (this.status == null) {
            this.status = "Success";
        }
        if (this.transactionDateAndTime == null) {
            this.transactionDateAndTime = Instant.now();
        }
    }

    private static String zeroPad(Integer v, int width) {
        String s = String.valueOf(v);
        return s.length() >= width ? s : "0".repeat(width - s.length()) + s;
    }
}
