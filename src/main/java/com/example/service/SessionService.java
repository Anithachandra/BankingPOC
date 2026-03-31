package com.example.service;

import com.example.entity.Sessions;
import com.example.entity.Users;
import com.example.repository.SessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;

@Service
public class SessionService {

    @Autowired
    private SessionRepository sessionRepo;

    public Sessions loginAndClosePrevious(Users user) {
        Optional<Sessions> opt =
                sessionRepo.findTopByUserIdAndLogOutTimeIsNullOrderByLoginTimeDesc(user.getId());
        if (opt.isPresent()) {

            Sessions open = opt.get();
            open.setLogOutTime(LocalTime.now());
            open.computeDuration();
            sessionRepo.save(open);

        }

        Sessions sessions = new Sessions();
        sessions.setUser(user);
        sessions.setLoginTime(LocalTime.now());
        sessions.setDate(LocalDate.now());

        return sessionRepo.save(sessions);
    }


    public Optional<Sessions> logout(Integer userId, Integer logId) {
        Optional<Sessions> target;

        if (logId != null) {
            target = sessionRepo.findByIdAndUserId(logId,userId);
        } else {
            target = sessionRepo.findTopByUserIdAndLogOutTimeIsNullOrderByLoginTimeDesc(userId);
        }

        return target.map(s -> {
            s.setLogOutTime(LocalTime.now());
            s.computeDuration();
            return sessionRepo.save(s);
        });
    }

}
