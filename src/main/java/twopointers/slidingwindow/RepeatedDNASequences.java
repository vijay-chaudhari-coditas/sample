package twopointers.slidingwindow;

import java.util.*;

public class RepeatedDNASequences {
    public static List<String> findRepeatedDnaSequences(String s) {
        List<String> ans = new ArrayList<>();
        Map<String, Integer> map = new HashMap<>();
        for(int i=0; i<s.length()-9;i++) {
            String str = s.substring(i,i+10);
            map.put(str, map.getOrDefault(str, 0)+1);
        }
        for(String str: map.keySet()) {
            if(map.get(str)>=2) ans.add(str);
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(findRepeatedDnaSequences("AAAAAAAAAAA"));
    }
}
