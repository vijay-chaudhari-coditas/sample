package concurrency;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class MyBlockingQueue<T> {
    private int max;
    private Queue<T> queue = new LinkedList<>();
    private ReentrantLock reentrantLock = new ReentrantLock(true);
    private Condition notEmpty = reentrantLock.newCondition();
    private Condition notFull = reentrantLock.newCondition();
    public MyBlockingQueue(int size) {
        this.max = size;
    }

    public void put(T t) {
        reentrantLock.lock();
        try {
            if(queue.size()==max) {
                notFull.await();
            }
            queue.add(t);
            notEmpty.signalAll();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            reentrantLock.unlock();
        }
    }

    public T take() {
        reentrantLock.lock();
        try {
          if(queue.isEmpty()) {
              notEmpty.await();
          }
          T item = queue.remove();
          notFull.signalAll();
          return item;
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            reentrantLock.unlock();
        }
    }

    public synchronized void putV2(T t) throws InterruptedException {
        while(queue.size()==max) {
            wait();
        }
        queue.add(t);
        notifyAll();
    }

    public synchronized T takeV2() throws InterruptedException {
        while(queue.isEmpty()) {
            wait();
        }
        T item = queue.remove();
        notifyAll();
        return item;
    }

    public static void main(String[] args) {
        MyBlockingQueue<Integer> queue = new MyBlockingQueue<>(5); // Queue with a capacity of 5

        // Producer thread
        Thread producer = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                try {
                    queue.put(i);
                    System.out.println("Produced: " + i);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

        // Consumer thread
        Thread consumer = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                try {
                    int item = queue.take();
                    System.out.println("Consumed: " + item);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

        producer.start();
        consumer.start();

        try {
            producer.join();
            consumer.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
