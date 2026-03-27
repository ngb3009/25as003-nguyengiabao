package Multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Bai7_ThreadPool {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(5);

        for (int i = 1; i <= 100; i++) {
            int taskId = i;
            executor.submit(() -> {
                System.out.println("Task " + taskId + " đang chạy bởi " + Thread.currentThread().getName());
            });
        }

        executor.shutdown();
    }
}