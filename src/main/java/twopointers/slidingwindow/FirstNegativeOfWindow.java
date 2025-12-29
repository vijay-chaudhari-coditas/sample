package twopointers.slidingwindow;

import org.jvnet.staxex.BinaryText;

import java.util.ArrayList;
import java.util.List;

public class FirstNegativeOfWindow {
    static List<Integer> firstNegInt(int arr[], int k) {
        List<Integer> result =new ArrayList<>();
        int min=0, lastMinIndex=0;
        boolean firstNegative=false;
        for(int r=0; r<arr.length; r++) {
            if(arr[r] < 0 && !firstNegative) {
                min = arr[r];
                firstNegative=true;
                lastMinIndex = r;
            }
           if(r >= k-1) {
               if(r-k+1 > lastMinIndex) {
                   result.add(0);
                   firstNegative = false;
               }
               else result.add(min);
              if(arr[r]<0) {
                  min = arr[r];
                  firstNegative = true;
                  lastMinIndex = r;
              }
           }
        }
        return result;
     }

    public static void main(String[] args) {
        System.out.println(firstNegInt(new int[]{12, 1, 3, 5}, 3));
    }
}
