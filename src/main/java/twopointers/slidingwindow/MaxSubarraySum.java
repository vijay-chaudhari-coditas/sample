package twopointers.slidingwindow;

/*
* Fixed size sliding window
* */
public class MaxSubarraySum {

    public static int findMaxSubarraySum(int[] arr, int k) {
        int maxValue = Integer.MIN_VALUE;
        int sum = 0;
        for(int i=0; i<arr.length; i++) {
            sum += arr[i];
            if(i >= k-1) {
                maxValue = Math.max(maxValue, sum);
                sum -= arr[i-(k-1)];
            }
        }
        return maxValue;
    }

    public static void main(String[] args) {
        System.out.println(findMaxSubarraySum(new int[]{4,2,1,7,8,1,2,8,1,0}, 3));
    }
}
