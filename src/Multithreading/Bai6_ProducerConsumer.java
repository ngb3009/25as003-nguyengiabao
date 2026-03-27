package Multithreading;

import java.util.LinkedList;
import java.util.Queue;

public class Bai6_ProducerConsumer {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        int MAX_SIZE = 5;

        Thread producer = new Thread(() -> {
            int value = 0;
            while (true) {
                synchronized (queue) {
                    while (queue.size() == MAX_SIZE) {
                        try { queue.wait(); } catch (InterruptedException e) {}
                    }
                    queue.add(value);
                    System.out.println("Produced: " + value++);
                    queue.notify();
                }
            }
        });

        Thread consumer = new Thread(() -> {
            while (true) {
                synchronized (queue) {
                    while (queue.isEmpty()) {
                        try { queue.wait(); } catch (InterruptedException e) {}
                    }
                    int consumedValue = queue.poll();
                    System.out.println("Consumed: " + consumedValue);
                    queue.notify();
                }
            }
        });

        producer.start();
        consumer.start();
    }
}