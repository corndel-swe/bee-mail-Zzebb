package com.beemail;

public class User {
    private String id;
    private String userName;
    private App app;

    public User(String id, String userName) {
        this.id = id;
        this.userName = userName;
    }

    public void addUser(App app){
        app.addUser(this);
    }

    public void setApp(App app) {
        this.app = app;
    }
}
