package concurrency;

public class Stoppable implements Runnable{

    private boolean isStopped = false;

    public synchronized void requestStop() {
        this.isStopped = true;
    }

    public boolean isStoppedRequested() {
        return this.isStopped;
    }

    private void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        while(!isStoppedRequested()) {
            sleep(1000);
            System.out.println("...");
        }
        System.out.println("Stopped");
    }

    public static void main(String[] args) {
        Stoppable stoppable = new Stoppable();
        Thread thread = new Thread(stoppable, "The thread");
        thread.start();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Requesting stop");
        stoppable.requestStop();
        System.out.println("stop requested");
    }
}
