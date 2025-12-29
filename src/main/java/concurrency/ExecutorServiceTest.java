package concurrency;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorServiceTest {
    public static void main(String[] args) {
        int count = Runtime.getRuntime().availableProcessors();
        ExecutorService executorService = Executors.newFixedThreadPool(count);
        for(int i=0; i<100;i++) {
            executorService.execute(new ComputeIntensiveTask());
        }
    }
}

class ComputeIntensiveTask implements Runnable{

    @Override
    public void run() {
        System.out.println("Intensive task running");
    }
}