package Multithreading;

import java.util.Vector;

public class ProducerConsumer {
    public static void main(String[] args) {
        Vector sharedQueue = new Vector();
        int size = 4;
        Thread producerThread = new Thread(new Producer(sharedQueue, size));
        Thread consumerThread = new Thread(new Consumer(sharedQueue, size));
        producerThread.start();
        consumerThread.start();
    }
}


class Producer implements Runnable{
    private final Vector<Integer> sharedQueue;
    private final int size;

    public Producer(Vector<Integer> sharedQueue, int size) {
        this.sharedQueue = sharedQueue;
        this.size = size;
    }

    @Override
    public void run() {
        for(int i=0; i<7; i++) {
            System.out.println("Produced: " + i);
            try {
                produce(i);
            } catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
        }
    }

    private void produce(int i) throws InterruptedException {
        while(sharedQueue.size() == size) {
            synchronized (sharedQueue) {
                System.out.println("The queue is full: " + size);
                sharedQueue.wait();
            }
        }
        synchronized (sharedQueue) {
            sharedQueue.add(i);
            sharedQueue.notifyAll();
        }
    }
}

class Consumer implements Runnable{

    private final Vector<Integer> sharedQueue;
    private final int size;

    Consumer(Vector<Integer> sharedQueue, int size) {
        this.sharedQueue = sharedQueue;
        this.size = size;
    }

    @Override
    public void run() {
        while(true) {
            try {
                System.out.println("Consumed: " + consume());
                Thread.sleep(50);
            } catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
        }
    }

    private int consume() throws InterruptedException {
        while(sharedQueue.isEmpty()) {
            synchronized (sharedQueue) {
                System.out.println("Queue is empty");
                sharedQueue.wait();
            }
        }

        synchronized (sharedQueue) {
            sharedQueue.notifyAll();
            return (Integer) sharedQueue.remove(0);
        }
    }
}