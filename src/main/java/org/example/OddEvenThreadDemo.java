package org.example;

public class OddEvenThreadDemo {

    private final Object lock = new Object();
    private int number = 1;
    private final int MAX = 20;


    class OddThread extends Thread {
        @Override
        public void run() {
            while (number <= MAX) {
                synchronized (lock) {
                    if (number % 2 == 1) {
                        System.out.println("Odd Thread: " + number);
                        number++;
                        lock.notify(); // wake up even thread
                    } else {
                        try {
                            lock.wait(); // wait until odd number comes
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
    }


    class EvenThread extends Thread {
        @Override
        public void run() {
            while (number <= MAX) {
                synchronized (lock) {
                    if (number % 2 == 0) {
                        System.out.println("Even Thread: " + number);
                        number++;
                        lock.notify(); // wake up odd thread
                    } else {
                        try {
                            lock.wait(); // wait until even number comes
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        OddEvenThreadDemo demo = new OddEvenThreadDemo();

        Thread t1 = demo.new OddThread();
        Thread t2 = demo.new EvenThread();

        t1.start();
        t2.start();
    }
}
