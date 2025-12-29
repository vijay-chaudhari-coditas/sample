package twopointers.slidingwindow;

public class BinarySubarrayWithSum {

    public static int fun(int[] nums, int goal) {
        if(goal < 0) return 0;
        int result=0;
        int sum=0;
        int windowStart=0;
        for(int windowEnd=0; windowEnd<nums.length; windowEnd++) {
            sum += nums[windowEnd];
            while(sum > goal && windowStart <= windowEnd) {
                sum -= nums[windowStart];
                windowStart++;
            }
            result += (windowEnd-windowStart+1);
        }
        return result;
    }
    public static int numSubarraysWithSum(int[] nums, int goal) {
       return fun(nums, goal) - fun(nums, goal-1);
    }

    public static void main(String[] args) {
        System.out.println(numSubarraysWithSum(new int[]{0,0,0,0,0}, 0));
    }

}
