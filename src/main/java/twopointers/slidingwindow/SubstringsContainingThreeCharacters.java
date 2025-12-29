package twopointers.slidingwindow;

import java.util.HashMap;
import java.util.Map;

public class SubstringsContainingThreeCharacters {
    public static int numberOfSubstrings(String s) {
        int windowStart=0, result=0;
        int[] count = new int[3];
        for(int windowEnd=0; windowEnd<s.length(); windowEnd++) {
            count[s.charAt(windowEnd)-'a']++;
            while(count[0]>0 && count[1]>0 && count[2]>0) {
                result += s.length()-windowEnd;
                count[s.charAt(windowStart)-'a']--;
                windowStart++;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(numberOfSubstrings("abcabc"));
    }
}
