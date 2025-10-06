package org.example;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class MapThreadDemo {


    private static Map<Integer, String> hashMap = Collections.synchronizedMap(new HashMap<>());


    private static Map<Integer, String> concurrentMap = new ConcurrentHashMap<>();

    public static void main(String[] args) throws InterruptedException {
        System.out.println(" Demonstrating synchronized HashMap ");
        runDemo(hashMap);

        System.out.println("\n Demonstrating ConcurrentHashMap ");
        runDemo(concurrentMap);
    }

    private static void runDemo(Map<Integer, String> map) throws InterruptedException {
        Runnable task = () -> {
            for (int i = 1; i <= 1000; i++) {
                map.put(i, Thread.currentThread().getName());
            }
        };

        Thread t1 = new Thread(task, "T1");
        Thread t2 = new Thread(task, "T2");
        Thread t3 = new Thread(task, "T3");

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("Final size of map: " + map.size());
    }
}