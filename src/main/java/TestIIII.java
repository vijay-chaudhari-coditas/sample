import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TestIIII {
    public static ArrayList<ArrayList<Integer>> bucketize(final int[] arr) {
        Arrays.sort(arr);
        Map<Integer, Integer> map = new HashMap<>();
        Map<Integer, ArrayList<Integer>> freqMap = new HashMap<>();
        for(int i=0; i<arr.length+1; i++) {
            freqMap.put(i, new ArrayList<>());
        }
        for(int i: arr) {
            map.put(i, map.getOrDefault(i,0)+1);
        }
        for(int i: arr) {
            int index = map.get(i);
            ArrayList<Integer> llist = freqMap.get(index);
            if(!llist.contains(i)) llist.add(i);
        }
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        for(int key: freqMap.keySet()) {
            ArrayList<Integer> temp = freqMap.get(key);
            list.add(!temp.isEmpty()?temp:null);
        }
    int arrr[] = {1,2,3,4,5};
    return list;
    }

    public static int digital_root(int n) {
        // ...
        int result=0;
        while(n>0) {
            result += n%10;
            n=n/10;
            if(n==0 && result/10!=0) {
                n=result;
                result=0;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(digital_root(16));
    }
}
