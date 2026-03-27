package Multithreading;

public class Bai1_HelloThread {
    public static void main(String[] args) {
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Hello from Thread 1 (Runnable) - " + i);
            }
        });

        Thread thread2 = new Thread() {
            @Override
            public void run() {
                for (int i = 0; i < 5; i++) {
                    System.out.println("Hello from Thread 2 (Thread class) - " + i);
                }
            }
        };

        thread1.start();
        thread2.start();
    }
}