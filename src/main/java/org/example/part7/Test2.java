package org.example.part7;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Test2 {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        User user1 = new User(1,"ALi",23);

        String path  = "users.txt";

//        ObjectOutputStream   obj  = new ObjectOutputStream(new FileOutputStream(path));
//        obj.writeObject(user1);
//        obj.close();

        ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path));
        Object userRead =  ois.readObject();
        System.out.println(userRead.toString());
        ois.close();

    }
}
