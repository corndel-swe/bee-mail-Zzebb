package com.beemail;

public class Main {

    public static void main(String[] args) {
        App app = App.getApp();

        User user = new User("123", "Arthur");

        user.addUser(app);
    }

}
