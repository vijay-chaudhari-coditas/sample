package twopointers.slidingwindow;

import java.util.HashMap;
import java.util.Map;

/*
*
* Example 1:

Input: nums = [1,2,1,2,3], k = 2
Output: 7
Explanation: Subarrays formed with exactly 2 different integers: [1,2], [2,1], [1,2], [2,3], [1,2,1], [2,1,2], [1,2,1,2]

* Example 2:

Input: nums = [1,2,1,3,4], k = 3
Output: 3
Explanation: Subarrays formed with exactly 3 different integers: [1,2,1,3], [2,1,3], [1,3,4].
* */
public class SubArrayWithKDistinct {
    public static int subarraysWithKDistinct(int[] nums, int k) {
       return func(nums, k) - func(nums, k-1);
    }

    public static int subStringWithKDistinct(String s, int k) {
        return funcc(s, k) - funcc(s, k-1);
    }

    public static int func(int[] nums, int k) {
        int l=0, result=0;
        Map<Integer, Integer> map = new HashMap<>();
        if(k==0) return 0;
        for(int r=0; r<nums.length; r++) {
            map.put(nums[r], map.getOrDefault(nums[r],0)+1);
            while(map.size()>k) {
                map.put(nums[l], map.get(nums[l])-1);
                if(map.get(nums[l])==0) {
                    map.remove(nums[l]);
                }
                l++;
            }
            result+= (r-l+1);
        }
        return result;
    }

    public static int funcc(String s, int k) {
        int l=0, result=0;
        Map<Character, Integer> map = new HashMap<>();
        if(k==0) return 0;
        for(int r=0; r<s.length(); r++) {
            map.put(s.charAt(r), map.getOrDefault(s.charAt(r),0)+1);
            while(map.size()>k) {
                map.put(s.charAt(l), map.get(s.charAt(l))-1);
                if(map.get(s.charAt(l))==0) {
                    map.remove(s.charAt(l));
                }
                l++;
            }
            result+= (r-l+1);
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(subarraysWithKDistinct(new int[]{1, 1, 1, 1}, 2));
//        System.out.println(subStringWithKDistinct("cdad",4));
    }
}
