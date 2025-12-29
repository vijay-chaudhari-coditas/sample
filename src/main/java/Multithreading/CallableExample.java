package Multithreading;

import java.util.Random;
import java.util.concurrent.*;

class Task implements Callable<Integer> {

    @Override
    public Integer call() throws Exception {
        System.out.println("Generating random number");
        Thread.sleep(3000);
        return new Random().nextInt();
    }
}

public class CallableExample {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService service = Executors.newFixedThreadPool(10);
        Future<Integer> future = service.submit(new Task());
        System.out.println(future.get());
    }
}
