package Multithreading;

public class Bai2_JoinThread {
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(() -> System.out.println("Task 1 hoàn thành!"));
        Thread t2 = new Thread(() -> System.out.println("Task 2 hoàn thành!"));

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("Cả 2 thread đã xong. Main thread exit!");
    }
}