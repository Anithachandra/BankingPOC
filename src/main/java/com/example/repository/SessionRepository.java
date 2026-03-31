package com.example.repository;

import com.example.entity.Sessions;
import com.example.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SessionRepository extends JpaRepository<Sessions,Integer> {
    Optional<Sessions> findTopByUserIdAndLogOutTimeIsNullOrderByLoginTimeDesc(Integer userId);

    Optional<Sessions> findByIdAndUserId(Integer logId, Integer userId);
}
