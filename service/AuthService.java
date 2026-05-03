package service;

import model.User;

public class AuthService {

    public static User login(String username, String password) {

        for (User u : DataStore.users) {
            if (u.username.equals(username) && u.password.equals(password)) {
                return u;
            }
        }
        return null;
    }
}