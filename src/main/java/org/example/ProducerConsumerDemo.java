package org.example;

import java.util.concurrent.*;


public class ProducerConsumerDemo {

    public static void main(String[] args) {
        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(5);
        int MAX_ITEMS = 10;

        Runnable producer = () -> {
            try {
                for (int i = 1; i <= MAX_ITEMS; i++) {
                    System.out.println("Producer produced: " + i);
                    queue.put(i);
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };


        Runnable consumer = () -> {
            try {
                for (int i = 1; i <= MAX_ITEMS; i++) {
                    int val = queue.take();
                    System.out.println("Consumer consumed: " + val);
                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };

        new Thread(producer).start();
        new Thread(consumer).start();
    }
}
