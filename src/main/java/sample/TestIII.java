package sample;

class parent {
    public int sum(int a, int b) {
        int c= a/b;
        return a;
    }
}

class child extends parent{
    public int sum(int a, int b) {
        return a+b;
    }
}

public class TestIII {
    public static void main(String[] args) {
        parent p = new child();
        System.out.println(p.sum(1,2));
    }
}
