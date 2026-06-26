package org.example.part8;

public class IshigiYandir {
    private boolean islight = false;

    public synchronized void check() throws InterruptedException {
        while(!islight){
            System.out.println("Ishig sonludur ve get onu yandir");
            wait();
        }
        System.out.println("Gözləyən: İşıq yandı, mən də işimi gördüm!");
    }

    public synchronized void ishigiYandir() throws InterruptedException {
        islight = true;
        System.out.println("Ishiq yandi.");
       notify();
    }

    public static void main(String[] args) {
        IshigiYandir isth = new IshigiYandir();
        new Thread(()->{
            try {
                isth.check();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }).start();

        new Thread(()->{
            try {
                isth.ishigiYandir();
            } catch (InterruptedException e) {}
        }).start();
    }
}
