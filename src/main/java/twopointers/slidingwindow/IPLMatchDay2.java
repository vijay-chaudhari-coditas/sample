package twopointers.slidingwindow;

import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;

public class IPLMatchDay2 {
    static ArrayList<Integer> max_of_subarrays(int arr[], int n, int k) {
        ArrayList<Integer> result = new ArrayList<>();
        Deque<Integer> dq = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            // Remove indices out of the current window
            while (!dq.isEmpty() && dq.peek() <= i - k) {
                dq.poll();
            }

            // Remove smaller elements from the back
            while (!dq.isEmpty() && arr[dq.peekLast()] < arr[i]) {
                dq.pollLast();
            }

            dq.offer(i); // Add current index

            // Window is formed
            if (i >= k - 1) {
                result.add(arr[dq.peek()]); // Max of current window
            }
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println(max_of_subarrays(new int[]{8,5,10,7,9,4,15,12,90,13}, 10, 4)); //3 3 4 5 5 5 6
    }

}
