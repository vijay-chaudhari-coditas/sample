package sample;

/*
Example 1:

Input: expression = "-1/2+1/2"
Output: "0/1"
Example 2:

Input: expression = "-1/2+1/2+1/3"
Output: "1/3"
Example 3:

Input: expression = "1/3-1/2"
Output: "-1/6"
 */
public class FractionAddition {
//    public static String fractionAddition(String expression) {
//
//    }

    public static void solve(String a, String b, char op) {
        int n1,n2,d1,d2;
        int N, D;
        if(a.charAt(0) == '-') {
            n1 = Character.getNumericValue(b.charAt(0));
            d1 = Character.getNumericValue(b.charAt(1));
            n2 = Character.getNumericValue(a.charAt(0));
            d2 = Character.getNumericValue(b.charAt(1));
        } else {
            n2 = Character.getNumericValue(b.charAt(0));
            d2 = Character.getNumericValue(b.charAt(2));
            n1 = Character.getNumericValue(a.charAt(0));
            d1 = Character.getNumericValue(a.charAt(2));
        }
        if(d1==d2) {
            if(op == '-') {
                N = n1-n2;
            } else {
                N = n1+n2;
            }
            D = d1;
        }
        else {
            n1 = n1*d2;
            n2 = n2*d1;
            D = d1*d2;
            if(op == '-') {
                N = n1-n2;
            } else {
                N = n2+n1;
            }
        }
        System.out.println(N + "/" + D);
    }

    public static void main(String[] args) {
        solve("-1/2", "1/2", '+');
    }
}
