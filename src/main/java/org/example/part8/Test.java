package org.example.part8;

public class Test {
    public static void main(String[] args) {
        System.out.println("Proqram asinxorn olaraq bashliyir");
        Thread thread = new Thread(()->{
            for (int i = 0;i<100;i++) {
                System.out.println(i);
            }
        });
        thread.start();
        try {
            thread.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("proqram bitecek...");
    }
}
