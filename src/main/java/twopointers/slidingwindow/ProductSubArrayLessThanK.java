package twopointers.slidingwindow;

public class ProductSubArrayLessThanK {
    public static long countSubArrayProductLessThanK(long arr[], int n, long k) {
        int start=0;
        long pr=1, res=0;
        for(int end=0; end<n; end++) {
            pr*=arr[end];
            while(pr >= k && start <= end) {
                pr /= arr[start++];
            }
            res += (end-start+1);
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(countSubArrayProductLessThanK(new long[]{1, 9, 2, 8, 6, 4, 3},7, 100));
    }
}
