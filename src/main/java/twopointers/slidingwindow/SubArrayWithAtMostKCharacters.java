package twopointers.slidingwindow;


import java.util.HashMap;
import java.util.Map;

/*
*
* Input: arr[] = [1, 2, 2, 3], k = 2
Output: 9
Explanation: Subarrays with at most 2 distinct elements are: [1], [2], [2], [3], [1, 2], [2, 2], [2, 3], [1, 2, 2] and [2, 2, 3].

Input: arr[] = [1, 1, 1], k = 1
Output: 6
Explanation: Subarrays with at most 1 distinct element are: [1], [1], [1], [1, 1], [1, 1] and [1, 1, 1].

Input: arr[] = [1, 2, 1, 1, 3, 3, 4, 2, 1], k = 2
Output: 24
Explanation: There are 24 subarrays with at most 2 distinct elements.
* */
public class SubArrayWithAtMostKCharacters {

    public static int atMostK(int arr[], int k) {
        Map<Integer, Integer> map = new HashMap<>();
        int l=0, result=0;
        for(int r=0; r<arr.length; r++) {
            map.put(arr[r], map.getOrDefault(arr[r],0)+1);
            while(map.size() > k) {
                map.put(arr[l], map.get(arr[l])-1);
                if(map.get(arr[l])==0) {
                    map.remove(arr[l]);
                }
                l++;
            }
            result += r-l+1;
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(atMostK(new int[]{1, 2, 1, 1, 3, 3, 4, 2, 1}, 2));
    }
}
