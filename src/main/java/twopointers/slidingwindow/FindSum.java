package twopointers.slidingwindow;

import java.util.HashSet;

public class FindSum {
    static boolean findsum(int arr[]) {
        HashSet<Integer> ans = new HashSet<>();
        int prefix = 0;
        for(int nums :arr){
            prefix += nums;
            if(prefix ==0|| ans.contains(prefix)) return true;
            ans.add(prefix);
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(findsum(new int[]{6,-10,-4,-6}));
    }
}
