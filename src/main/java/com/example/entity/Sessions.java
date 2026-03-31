package com.example.entity;


import jakarta.persistence.*;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;


@Entity
@Table(name = "sessions")
public class Sessions {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "date", nullable = false)
    private LocalDate date;

    @Column(name = "loginTime", nullable = false)
    private LocalTime loginTime;

    @Column(name = "logOutTime")
    private LocalTime logOutTime;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private Users user;

    @Column(name = "sessionTime",length = 8)
    private String sessionTime;


    public Integer getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Users getUser() {
        return user;
    }

    public void setUser(Users user) {
        this.user = user;
    }

    public LocalTime getLoginTime() {
        return loginTime;
    }

    public void setLoginTime(LocalTime loginTime) {
        this.loginTime = loginTime;
    }

    public LocalTime getLogOutTime() {
        return logOutTime;
    }

    public void setLogOutTime(LocalTime logOutTime) {
        this.logOutTime = logOutTime;
    }

    public String getSessionTime() {
        return sessionTime;
    }

    public void setSessionTime(String sessionTime) {
        this.sessionTime = sessionTime;
    }


    public void computeDuration() {
        if (date == null || loginTime == null || logOutTime == null) {
            this.sessionTime = null;
            return;
        }

        // If logout is before login, it crossed midnight → next day
        LocalDate logoutDate = logOutTime.isBefore(loginTime) ? date.plusDays(1) : date;

        LocalDateTime start = LocalDateTime.of(date, loginTime);
        LocalDateTime end   = LocalDateTime.of(logoutDate, logOutTime);

        long seconds = Duration.between(start, end).getSeconds();
        if (seconds < 0) seconds = 0;

        long hrs  = seconds / 3600;
        long mins = (seconds % 3600) / 60;
        long secs = seconds % 60;


        this.sessionTime = String.format("%02d:%02d:%02d", hrs, mins, secs);
    }


}
