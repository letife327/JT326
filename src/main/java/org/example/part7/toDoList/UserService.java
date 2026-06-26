package org.example.part7.toDoList;

import java.util.ArrayList;

public class UserService {

    public static ArrayList<User> users = new ArrayList<>();

    public String register(User user) {
        for (User user1 : users) {
            if (user1.username.equals(user.username)) {
                return "User already exist";
            }
        }
        users.add(user);
        return "User registered successfully";
    }

    public String login(User user) {
        for (User user1 : users) {
            if (user1.username.equals(user.username) && user1.password.equals(user.password)) {
                return "User successfully login";
            }
        }
        return "User or password is wrong";
    }

    public String update(User user, String password) {
 return null;
    }

}
