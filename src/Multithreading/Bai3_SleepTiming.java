package Multithreading;

import java.time.LocalTime;

public class Bai3_SleepTiming {

    private static Runnable createRunnable(int sleepTime) {
        return () -> {
            while (true) {
                try {
                    Thread.sleep(sleepTime);
                    System.out.println("Thread chạy mỗi " + sleepTime / 1000 + "s - Time: " + LocalTime.now());
                } catch (InterruptedException e) {
                    System.out.println("Thread bị ngắt!");
                    break;
                }
            }
        };
    }

    public static void main(String[] args) {
        Thread t1 = new Thread(createRunnable(1000));
        Thread t2 = new Thread(createRunnable(2000));
        Thread t3 = new Thread(createRunnable(3000));

        t1.start();
        t2.start();
        t3.start();
    }
}