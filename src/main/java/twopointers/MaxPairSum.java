package twopointers;

public class MaxPairSum {
    public static int minPairSum(int[] nums) {
        int maxSum = 0, i=0;
        while(i<nums.length) {
            int sum = nums[i]+nums[i+1];
            maxSum = Math.max(maxSum, sum);
            i+=2;
        }
        return maxSum;
    }

    public static void main(String[] args) {
        System.out.println(minPairSum(new int[]{}));
    }
}
