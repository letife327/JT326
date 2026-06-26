package org.example.part1.todoList;

import java.util.ArrayList;
import java.util.List;

public class UserService {

    public User register(ArrayList<User> list, int id, String username, String password) {
        for (int i = 0; i < list.size(); i++) {
            if (username.equals(list.get(i).getUsername())) {
                System.out.println("User already exist");
                return null;
            }
        }
        User user = new User(id, username, password);
        list.add(user);
        return user;
    }

    public User login(List<User> list, String username, String password) {
        for (int i = 0; i < list.size(); i++) {
            if (username.equals(list.get(i).getUsername()) && password.equals(list.get(i).getPassword())) {
                System.out.println("Successfully login!");
                return list.get(i);
            }
        }
        return null;
    }

}
