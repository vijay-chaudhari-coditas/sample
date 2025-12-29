package twopointers.slidingwindow;

import java.util.*;

public class DistinctElementInWindow {
    static ArrayList<Integer> countDistinct(int arr[], int k) {
        ArrayList<Integer> result = new ArrayList<>();
        Map<Integer, Integer> map = new HashMap<>();
        for(int r=0; r<arr.length; r++) {
            map.put(arr[r], map.getOrDefault(arr[r],0)+1);
            if(r>=k-1) {
                result.add(map.size());
                map.put(arr[r-k+1], map.get(arr[r-k+1])-1);
                if(map.get((arr[r-k+1]))==0) {
                    map.remove(arr[r-k+1]);
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(countDistinct(new int[]{1, 1, 1, 1, 1}, 3));
    }
}
