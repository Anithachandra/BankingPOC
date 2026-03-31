package com.example.repository;

import com.example.entity.Accounts;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<Accounts,Long> {
    Accounts findByUserId(Integer userId);

    Optional<Accounts> findByAccountNum(String accountNumberOfReceiver);
}
