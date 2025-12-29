package Multithreading;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class ProducerConsumerBlockingQueue {
    public static void main(String[] args) {
        BlockingQueue<Integer> blockingQueue = new LinkedBlockingQueue<>();
        Producerr p = new Producerr(blockingQueue);
        Consumerr c = new Consumerr(blockingQueue);

        p.start();
        c.start();
    }
}

class Producerr extends Thread{
    final BlockingQueue<Integer> blockingQueue;

    Producerr(BlockingQueue<Integer> blockingQueue) {
        super("PRODUCER");
        this.blockingQueue = blockingQueue;
    }

    public void run() {
        try {
            for(int i=0;i<7;i++) {
                System.out.println(getName() + " Produced: " + i);
                blockingQueue.put(i);
                Thread.sleep(200);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

class Consumerr extends Thread{
    final BlockingQueue<Integer> blockingQueue;

    Consumerr(BlockingQueue<Integer> blockingQueue) {
        this.blockingQueue = blockingQueue;
    }

    public void run() {
        try {
            while(true) {
                System.out.println(getName() + "consumed: " + blockingQueue.take());
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}