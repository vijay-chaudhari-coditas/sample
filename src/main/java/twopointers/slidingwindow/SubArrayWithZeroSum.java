package twopointers.slidingwindow;

public class SubArrayWithZeroSum {
    static boolean findsum(int arr[]) {
        int sum=0, l=0;
        for(int r=0;r<arr.length;r++) {
            sum+=arr[r];
            while(sum!=0) {
                sum -= arr[l];
                l++;
            }
            if(sum==0) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(findsum(new int[]{6,-10,-4,-6}));
    }
}
