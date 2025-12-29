public class SlidingWindow {
    public static int longestSubarray(int[] nums) {
        int i=0, N=nums.length, ans=0;
        long sum=0;
        for(int j=0; j<N; j++) {
            sum += nums[j];
            while(sum-(j-i+1) <= 1) sum+=nums[i++];
            ans = Math.max(ans, (j-i+1));
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(longestSubarray(new int[]{1,1,0,1}));
    }
}
