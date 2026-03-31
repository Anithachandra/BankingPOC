package com.example.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table (name = "users")
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "fullname", nullable = false)
    private String fullName;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "password", nullable= false)
    private String password;

    @Column(name = "aadharnumber", nullable = false,unique = true)
    private String aadharNumber;

    @Column(name = "mobileno", nullable = false, unique = true)
    private Long mobileNo;

    @Column(name = "dob", nullable = false)
    private LocalDate dob;

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    private List<Sessions> sessions = new ArrayList<>();


    public Users() {
    }

    public Users(String fullName, String email, String password, String aadharNumber, Long mobileNo, LocalDate dob) {
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.aadharNumber = aadharNumber;
        this.mobileNo = mobileNo;
        this.dob = dob;
    }

    public Integer getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Long getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(Long mobileNo) {this.mobileNo = mobileNo;}

    public String getAadharNumber() {
        return aadharNumber;
    }

    public void setAadharNumber(String aadharNumber) {
        this.aadharNumber = aadharNumber;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }
}
