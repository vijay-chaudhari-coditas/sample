//package twopointers.slidingwindow;
//
///*
//*
//* n = 4
//a[] = {1, -2, 2, -3}
//k = 2
//* */
//public class LargestSumSubArray {
//    public static long maxSumWithK(long a[], long n, long k) {
//        long sum=0, maxSum=0; int start=0;
//        for(int end=0; end<n; end++) {
//            sum+=a[end];
//            if(end >= k-1) {
//               while(start-k-1<end) {
//                   maxSum = Math.max(sum, maxSum);
//                   sum -= a[start-k-1];
//               }
//            }
//        }
//    }
//
//    public static void main(String[] args) {
//        System.out.println(maxSumWithK(new long[]{1,-2,2,-3}, 4, 2));
//    }
//}
