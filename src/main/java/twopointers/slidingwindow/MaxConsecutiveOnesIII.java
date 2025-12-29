package twopointers.slidingwindow;
/*
* https://leetcode.com/problems/max-consecutive-ones-iii/description/
* */
public class MaxConsecutiveOnesIII {
    public static int longestOnes(int[] nums, int k) {
        int result = 0;
        int windowStart = 0;
        int count=0;
        for(int windowEnd=0; windowEnd<nums.length; windowEnd++) {
            if(nums[windowEnd]==0) count++;
            while(count>k) {
                if(nums[windowStart]==0) count--;
                windowStart++;
            }
            result = Math.max(result, windowEnd-windowStart+1);
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(longestOnes(new int[]{0,0,0,1}, 4));
    }
}
