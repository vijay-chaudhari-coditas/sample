package twopointers;

import java.util.Arrays;

public class ThreeSumClosest {
    public static int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int min = Integer.MAX_VALUE/2;
        for(int i=0;i<nums.length;i++) {
           int left = i+1, right = nums.length-1;
           while(left < right) {
               int currentSum = nums[i] + nums[left] + nums[right];
               if(Math.abs(currentSum - target) < Math.abs(min - target)) {
                   min = currentSum;
               }
               if(currentSum < target) {
                   left++;
               } else if(currentSum > target) {
                   right--;
               } else {
                   return currentSum;
               }
           }
        }
        return min;
    }

    public static void main(String[] args) {
        System.out.println(threeSumClosest(new int[]{-1,2,1,-4}, 1));
    }
}
