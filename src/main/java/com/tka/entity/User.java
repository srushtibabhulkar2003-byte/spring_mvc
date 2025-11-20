package com.tka.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users")   // avoid MySQL reserved keyword "user"
public class User {

    @Id
    private int id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String mobile;

    @Column(nullable = false)
    private String dob;

    @Column(nullable = false)
    private String city;

    public User() {
    }

    public User(int id, String username, String password, String mobile, String dob, String city) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.mobile = mobile;
        this.dob = dob;
        this.city = city;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

    public String getDob() { return dob; }
    public void setDob(String dob) { this.dob = dob; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
}
