package twopointers.slidingwindow;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class FruitsIntoBaskets {
    public static int totalElements(Integer[] arr) {
        Map<Integer, Integer> map = new HashMap<>();
        int windowStart = 0;
        int result=0;
        for(int windowEnd=0; windowEnd<arr.length; windowEnd++) {
            map.put(arr[windowEnd], map.getOrDefault(arr[windowEnd],0)+1);
            while(map.size()>2) {
                int startVal = arr[windowStart];
                map.put(startVal, map.get(startVal) - 1);
                if (map.get(startVal) == 0) {
                    map.remove(startVal);
                }
                windowStart++;
            }
            result = Math.max(result, windowEnd-windowStart+1);
        }
        return result;
    }

    public static void main(String[] args) {
        Integer[] arr = new Integer[]{13,3,10,2,8,9,10,9,4,16,3,2,11,1,9,17,10};
        System.out.println(totalElements(arr));
    }
}
