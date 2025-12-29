package sample;

public class Singleton {
    private static Singleton singleton = null;
    public String s;

    private Singleton() {
        s = "Hello world";
    }

    public static Singleton getInstance() {
        if(singleton == null) {
            singleton = new Singleton();
        }
        return singleton;
    }

    public static void main(String[] args) {
        Singleton X = Singleton.getInstance();
        Singleton Y = Singleton.getInstance();
        System.out.println(X.hashCode() + ", " + Y.hashCode());
    }
}
