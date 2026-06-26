package org.example.part8;

import com.sun.jdi.PathSearchingVirtualMachine;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Test4 {
    private final Lock lock1 = new ReentrantLock();
    private final Lock lock2 = new ReentrantLock();
    public static int count = 0;

    public void increase1() throws InterruptedException {
        lock1.lock();
        Thread.sleep(30000);
        lock2.lock();
        lock1.unlock();
        lock2.unlock();

    }

    private void check() throws InterruptedException {
        lock1.lock();
        Thread.sleep(30000);
        lock2.lock();
        lock1.unlock();
        lock2.unlock();

    }

    public int getCount() {
        return count;
    }

    public static void main(String[] args) throws InterruptedException {
        Test4 test4 = new Test4();
        Thread t1 = new Thread(() -> {
            try {
                test4.increase1();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }, "Thread-1");
        Thread t2 = new Thread(() -> {
            try {
                test4.check();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }, "Thread-2");

        t1.start();
        t2.start();

    }
}
