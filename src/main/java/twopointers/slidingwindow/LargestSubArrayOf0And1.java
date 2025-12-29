package twopointers.slidingwindow;

/*
* Input: arr[] = [1, 0, 1, 1, 1, 0, 0]
Output: 6
Explanation: arr[1...6] is the longest subarray with three 0s and three 1s.

Input: arr[] = [0, 0, 1, 1, 0]
Output: 4
Explnation: arr[0...3] or arr[1...4] is the longest subarray with two 0s and two 1s.

Input: arr[] = [0]
Output: 0
Explnation: There is no subarray with an equal number of 0s and 1s.
* */

import java.util.HashMap;
import java.util.Map;

public class LargestSubArrayOf0And1 {

    public static int maxLen(int[] arr) {
       for(int i=0; i<arr.length; i++) {
           if(arr[i]==0) arr[i]=-1;
       }

       Map<Integer, Integer> map = new HashMap<>();
       int sum=0, res=0;
       map.put(0,-1);
       for(int i=0; i<arr.length; i++) {
           sum += arr[i];
           if(map.containsKey(sum)) {
               res = Math.max(res, i - map.get(sum));
           } else {
               map.put(sum, i);
           }
       }
       return res;
    }

    public static void main(String[] args) {
        System.out.println(maxLen(new int[]{1, 0, 1, 1, 1, 0, 0}));
    }

}
