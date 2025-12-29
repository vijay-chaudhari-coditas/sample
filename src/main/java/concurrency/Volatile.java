package concurrency;

public class Volatile implements Runnable{
    public volatile int count = 0;

    @Override
    public void run() {
        System.out.println("");
    }
}
