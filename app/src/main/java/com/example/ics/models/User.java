package com.example.ics.models;

import java.io.Serializable;

public class User implements Serializable, Identifiable {

    protected  String id;

    protected  String email;

    protected  String password;

    protected  boolean isadmin;

    public User() {
    }

    public User(String id, String email, String password, boolean isadmin) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.isadmin = isadmin;
    }
}