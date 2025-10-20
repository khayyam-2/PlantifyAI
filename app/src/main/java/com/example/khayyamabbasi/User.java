package com.example.khayyamabbasi;

public class User {
    private String name;
    private String email;
    private String userId;
    private long registrationDate;

    // Default constructor required for Firebase
    public User() {
    }

    // Constructor with name and email
    public User(String name, String email) {
        this.name = name;
        this.email = email;
        this.registrationDate = System.currentTimeMillis();
    }

    // Constructor with all fields
    public User(String name, String email, String userId) {
        this.name = name;
        this.email = email;
        this.userId = userId;
        this.registrationDate = System.currentTimeMillis();
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getUserId() {
        return userId;
    }

    public long getRegistrationDate() {
        return registrationDate;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setRegistrationDate(long registrationDate) {
        this.registrationDate = registrationDate;
    }
}