package twopointers.slidingwindow;
/*
*
* Input: x = 51, arr[] = [1, 4, 45, 6, 0, 19]
Output: 3
Explanation: Minimum length subarray is [4, 45, 6]


* Input: x = 100, arr[] = [1, 10, 5, 2, 7]
Output: 0
Explanation: No subarray exist*/
public class SmallestSubarrayII {
    public static int smallestSubWithSum(int x, int[] arr) {
        int l=0, sum=0, min=Integer.MAX_VALUE;
        for(int r=0; r<arr.length; r++) {
            sum += arr[r];
            while(sum>x) {
                min = Math.min(min, r-l+1);
                sum -= arr[l++];
            }
        }
        return Integer.MAX_VALUE == min?0:min;
    }

    public static void main(String[] args) {
        System.out.println(smallestSubWithSum(100, new int[]{1, 10, 5, 2, 7}));
    }
}
