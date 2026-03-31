package com.example.repository;

import com.example.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsersRepository extends JpaRepository<Users, Integer> {
    public Users findUsersByEmailAndPassword(String email, String password);

    Users findUsersByEmailOrAadharNumberOrMobileNo(String email, String aadharNumber, Long mobileNo);

    boolean existsByEmail(String email);

    boolean existsByAadharNumber(String aadharNumber);

    boolean existsByMobileNo(Long mobileNo);
}
