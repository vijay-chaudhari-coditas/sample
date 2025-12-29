package twopointers.slidingwindow;
/*
* Dynamic sliding window
* */
public class SmallestSubarray {

    public static int smallestSubarray(int target, int[] arr) {
        int minWindowSize = Integer.MAX_VALUE;
        int windowStart = 0;
        int currentWindowSum = 0;
        for(int windowEnd=0; windowEnd<arr.length; windowEnd++) {
            currentWindowSum += arr[windowEnd];
            while(currentWindowSum >= target) {
                minWindowSize = Math.min(minWindowSize, windowEnd-windowStart+1);
                currentWindowSum-=arr[windowStart];
                windowStart++;
            }
        }
        return minWindowSize;
    }

    public static void main(String[] args) {
        System.out.println(smallestSubarray(51, new int[]{1, 4, 45, 6, 0, 19}));
    }
}
