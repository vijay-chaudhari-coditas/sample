public class TestIII {
    public static int minSubArrayLen(int target, int[] nums) {
        int j = 0, i = 0, sum = 0, ans = Integer.MAX_VALUE, N = nums.length;

        for (; j < N; j++) {
            sum += nums[j];  // Expand the window

            while (sum >= target) {  // Shrink the window when sum meets/exceeds target
                ans = Math.min(ans, j - i + 1);
                sum -= nums[i++];  // Remove leftmost element
            }
        }

        return ans == Integer.MAX_VALUE ? 0 : ans;  // If no valid subarray, return 0
    }

    public static void main(String[] args) {
        System.out.println(minSubArrayLen(11, new int[]{1,1,1,1,1,1,1,1}));
    }
}
