package org.example.part8;

public class Test2 {
    static volatile Long count;

    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer();
        Thread t1 = new Thread(() -> {
           for (int i = 1; i <= 10000; i++) {
               sb.append("ali ");
           }
        });
        Thread t2 = new Thread(() -> {
            for (int i = 1; i <= 10000; i++) {
                sb.append("salam ");
            }
        });

        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        String result = sb.toString();
        System.out.println(result.length());

    }
}
