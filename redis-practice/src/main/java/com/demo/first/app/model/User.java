package com.demo.first.app.model;

import java.io.Serializable;

// POJO -> Plain Old Java Objects
public class User implements Serializable {

    private int id;
    private String name;
    private String email;

    public User(int id, String name, String email){
        this.id = id;
        this.name= name;
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
