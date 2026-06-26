package org.example.part8;

import java.util.ArrayList;
import java.util.List;

public class CustomThread implements Runnable {
    List<Integer> list = new ArrayList<>();
    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            list.add(i);
        }
        System.out.println(list);
    }
}
