package com.example.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "accounts")
public class Accounts {

    @Id
    @SequenceGenerator(name = "accountIdSeqGen", sequenceName = "account_id_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "accountIdSeqGen")
    private Long id;

    @Column(name = "accountNum", nullable = false, unique = true)
    private String accountNum;

    @OneToOne(optional = false, cascade = CascadeType.PERSIST)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private Users user;

    @Column(nullable=false)
    private String status = "ACTIVE";

    @Column(nullable=false)
    private Instant createdAt = Instant.now();

    @Column(name = "accountType", nullable = false)
    private String accountType;

    @Column(name = "availablebalance", nullable = false)
    private Long availableBalance;


    @PrePersist
    private void prePersist() {
        if (this.accountNum == null) {
            String prefix = "AC";
            String year = String.valueOf(java.time.ZonedDateTime.now(java.time.ZoneOffset.UTC).getYear());
            this.accountNum = prefix + year + zeroPad(this.id, 10);
        }

        if (this.status == null) {
            this.status = "ACTIVE";
        }
        if (this.createdAt == null) {
            this.createdAt = Instant.now();
        }
        if (this.accountType == null) {
            this.accountType = "SAVINGS"; // <-- pick a sensible default or remove nullable=false
        }
        if (this.availableBalance == null) {
            this.availableBalance = 0L;    // <-- ensure NOT NULL is satisfied
        }
    }

    private static String zeroPad(Long v, int width) {
        String s = String.valueOf(v);
        return s.length() >= width ? s : "0".repeat(width - s.length()) + s;
    }

    public Long getId() {
        return id;
    }

    public String getAccountNum() {
        return accountNum;
    }

    public void setAccountNum(String accountNum) {
        this.accountNum = accountNum;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public Long getAvailableBalance() {
        return availableBalance;
    }

    public void setAvailableBalance(Long availableBalance) {
        this.availableBalance = availableBalance;

    }

    public Users getUser() {
        return user;
    }

    public void setUser(Users user) {
        this.user = user;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
