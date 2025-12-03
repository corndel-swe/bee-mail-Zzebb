package com.beemail;

import java.util.ArrayList;
import java.util.List;

public class App {

    private static App app;
    private List<User> users = new ArrayList<>();

    private App() {
    }

    public static App getApp() {
        if (app == null) {
            app = new App();
        }

        return app;
    }

    public void addUser(User user) {
        users.add(user);
        user.setApp(this);
    }
}
