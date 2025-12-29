import java.util.Arrays;
import java.util.Random;

public class MergeTwoSortedArrays {
    public static void merge(int[] num1, int m, int[] num2, int n) {
        int j=0;
        for(int i=m; i<m+n; i++) {
            num1[i] = num2[j];
            j++;
        }
        Arrays.sort(num1);
//        for(int no: num1) {
//            System.out.println(no);
//        }
    }

    public static void mergeII(int[] num1, int m, int[] num2, int n) {
        int i = m-1, j=n-1, k=m+n-1;
        while(j>=0) {
            if(i>=0 && num1[i] > num2[j]) {
                num1[k--] = num1[i--];
            } else {
                num1[k--] = num2[j--];
            }
        }
//        for(int no: num1) {
//            System.out.print(no + " ");
//        }
    }

    public static void main(String[] args) {
        int m = 50_00_000;
        int n = 50_00_000;
        int[] num1 = new int[m+n];
        int[] num2 = new int[n];

        Random random = new Random();
        for(int i=0; i<m; i++) {
            num1[i] = random.nextInt(1_00_00_000);
        }
        for(int i=0; i<n; i++) {
            num2[i] = random.nextInt(50_00_000);
        }
        Arrays.sort(num1);
        Arrays.sort(num2);

        long start = System.currentTimeMillis();
        merge(num1, m, num2, n);
        long end = System.currentTimeMillis();
        System.out.println("Approach I: " + (end-start));

        start = System.currentTimeMillis();
        mergeII(num1, m, num2, n);
        end = System.currentTimeMillis();
        System.out.println("Approach II: " + (end-start));
    }
}
