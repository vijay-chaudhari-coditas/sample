package concurrency;

import java.util.LinkedList;
import java.util.Queue;

public class ProducerConsumerSolution {
    public static void main(String[] args) {
        Queue<Integer> sharedQueue = new LinkedList<>();
        int size = 4;
        Thread prodThread = new Thread(new Producer(sharedQueue, size));
        Thread consThread = new Thread(new Consumer(sharedQueue, size));

        prodThread.start();
        consThread.start();
    }
}

class Producer implements Runnable {

    private final Queue<Integer> sharedQueue;
    private final int SIZE;

    Producer(Queue<Integer> sharedQueue, int size) {
        this.sharedQueue = sharedQueue;
        SIZE = size;
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            synchronized (sharedQueue) {
                while (sharedQueue.size() == SIZE) {
                    System.out.println("Queue is FULL");
                    try {
                        sharedQueue.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                System.out.println("Produced: " + i);
                sharedQueue.add(i);
                sharedQueue.notifyAll();
            }
        }
    }
}

class Consumer implements Runnable {

    private final Queue<Integer> sharedQueue;
    private final int SIZE;

    Consumer(Queue<Integer> sharedQueue, int size) {
        this.sharedQueue = sharedQueue;
        SIZE = size;
    }

    @Override
    public void run() {
        while (true) {
            synchronized (sharedQueue) {
                while (sharedQueue.isEmpty()) {
                    try {
                        sharedQueue.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                System.out.println("Consumed: " + sharedQueue.poll());
                sharedQueue.notifyAll();
            }
            try {
                Thread.sleep(500);  // Simulating processing delay
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}