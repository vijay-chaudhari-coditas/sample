package sample;

public class SwitchExpressions {
    static boolean check(String name) {
        switch (name) {
            case "Vijay":
            case "Kalpesh":
                return true;
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(check("Vijay"));
    }
}
