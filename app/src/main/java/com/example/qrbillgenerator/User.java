package com.example.qrbillgenerator;

public class User {
    private int id;
    private String name, email, pass;

    public User() {
        // Default constructor
    }

    public User(int id, String name, String email, String pass) {
        this.name = name;
        this.email = email;
        this.pass = pass;
    }
    public User(String name, String email, String pass) {
        this.name = name;
        this.email = email;
        this.pass = pass;
    }



    // Getters and setters (optional, if you need to access and modify the fields outside the class)
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }
}

