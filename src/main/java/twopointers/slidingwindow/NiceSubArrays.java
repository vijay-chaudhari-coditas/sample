package twopointers.slidingwindow;

public class NiceSubArrays {

    public static int fun(int[] nums, int goal) {
        if(goal < 0) return 0;
        int result=0;
        int sum=0;
        int windowStart=0;
        for(int windowEnd=0; windowEnd<nums.length; windowEnd++) {
            sum += (nums[windowEnd]%2);
            while(sum > goal && windowStart <= windowEnd) {
                sum -= (nums[windowStart]%2);
                windowStart++;
            }
            result += (windowEnd-windowStart+1);
        }
        return result;
    }
    public static int numberOfSubarrays(int[] nums, int k) {
        return fun(nums, k) - fun(nums, k-1);
    }

    public static void main(String[] args) {
        System.out.println(numberOfSubarrays(new int[]{1,1,2,1,1}, 3));
    }
}
