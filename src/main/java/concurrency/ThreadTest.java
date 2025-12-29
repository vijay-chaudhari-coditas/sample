package concurrency;

public class ThreadTest {


    public static void main(String[] args) {
        final String s1 = "Test1";
        final String s2 = "Test2";
        Thread t1= new Thread(new Resource1(s1, s2));
        Thread t2 = new Thread(new Resource2(s1,s2));
        t1.start();
        t2.start();
    }
}
class Resource1 implements Runnable{

private String r1;
    private String r2;
    public Resource1(String s1, String s2){
        r1=s1;
        r2=s2;
    }
    @Override
    public void run() {
        synchronized (r1){
            System.out.println("resouce1 with "+ r1);

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            synchronized (r2){
                System.out.println("resouce1 with "+ r2);
            }
        }
    }
}

class Resource2 implements Runnable{

    private String r1;
    private String r2;
    public Resource2(String s1, String s2){
        r1=s1;
        r2=s2;
    }
    @Override
    public void run() {
        synchronized (r2){
            System.out.println("resouce2 with "+ r2);

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            synchronized (r1){
                System.out.println("resouce2 with "+ r1);
            }
        }
    }
}
