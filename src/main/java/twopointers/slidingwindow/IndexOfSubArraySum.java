package twopointers.slidingwindow;

import java.util.ArrayList;
/*
* Input: arr[] = [1, 2, 3, 7, 5], target = 12
Output: [2, 4]
Explanation: The sum of elements from 2nd to 4th position is 12.

Input: arr[] = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10], target = 15
Output: [1, 5]
Explanation: The sum of elements from 1st to 5th position is 15.

Input: arr[] = [5, 3, 4], target = 2
Output: [-1]
Explanation: There is no subarray with sum 2.
* */
public class IndexOfSubArraySum {
    static ArrayList<Integer> subarraySum(int[] arr, int target) {
        int l=0, sum=0;
        ArrayList<Integer> result = new ArrayList<>();
        for(int r=0; r<arr.length; r++) {
            sum += arr[r];
            while(sum>target) {
                sum-=arr[l++];
            }
            if(sum==target) {
                result.add(l+1);
                result.add(r+1);
                return result;
            }
        }
        result.add(-1);
        return result;
    }

    public static void main(String[] args) {
        System.out.println(subarraySum(new int[]{5, 3, 4}, 2));
    }
}
