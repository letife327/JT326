package org.example.part8;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Test5 {

    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(10);

        System.out.println("Salam");

        for (int i = 1; i <= 100; i++) {
            int finalI = i;
            executorService.execute(()->{
                System.out.println(finalI);
            });
        }
        executorService.shutdown();

        System.out.println("Proqram davam edir");
    }
}
