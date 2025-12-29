package twopointers.slidingwindow;

public class NumberOfSubArrays {

    static long countSubarray(int N, int A[], long L, long R) {
        return countAtMost(A, R) - countAtMost(A, L - 1);
    }

    static long countAtMost(int[] A, long bound) {
        int l = 0;
        long sum = 0, count = 0;

        for (int r = 0; r < A.length; r++) {
            sum += A[r];
            while (l <= r && sum > bound) {
                sum -= A[l++];
            }
            count += (r - l + 1);  // Count subarrays ending at r
        }

        return count;
    }
//    static long countSubarray(int N,int A[],long L,long R) {
//        int l=0;
//        long sum=0, result=0;
//        for(int r=0; r<A.length; r++) {
//            sum += A[r];
//            while(sum >= L && sum <= R) {
//                result+= (r-l+1);
//                sum -= A[l++];
//            }
//        }
//        return result;
//    }

    public static void main(String[] args) {
        System.out.println(countSubarray(4,new int[]{2, 3, 5, 8}, 4, 13));
    }
}
