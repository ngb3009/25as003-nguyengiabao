package Multithreading;

public class Bai8_Deadlock {
    static final Object lock1 = new Object();
    static final Object lock2 = new Object();

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("Thread 1: Đã giữ Lock 1...");
                try { Thread.sleep(100); } catch (InterruptedException e) {}
                System.out.println("Thread 1: Đang chờ Lock 2...");
                synchronized (lock2) {
                    System.out.println("Thread 1: Giữ cả 2 lock!");
                }
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (lock2) {
                System.out.println("Thread 2: Đã giữ Lock 2...");
                try { Thread.sleep(100); } catch (InterruptedException e) {}
                System.out.println("Thread 2: Đang chờ Lock 1...");
                synchronized (lock1) {
                    System.out.println("Thread 2: Giữ cả 2 lock!");
                }
            }
        });

        t1.start();
        t2.start();
    }
}