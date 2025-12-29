package concurrency;

public class Multithreading implements Runnable{

    @Override
    public void run() {
        System.out.println("My thread is running");
    }

    public static void main(String[] args) {
        Runnable runnable = () -> {
            System.out.println(Thread.currentThread().getName() + " is running");
        };

        Thread thread1 = new Thread(runnable, "Thread 1");
        thread1.start();
        Thread thread2 = new Thread(runnable, "Thread 2");
        thread2.start();

    }
}
