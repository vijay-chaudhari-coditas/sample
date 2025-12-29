package twopointers.slidingwindow;
import java.util.Set;

public class MaximumNumberOfVowels {
    public static int maxVowels(String s, int k) {
        int result=0,maxValue=0;
        Set<Character> set = Set.of('a','e','i','o','u');
        for(int l=0;l<s.length(); l++) {
            if(set.contains(s.charAt(l))) result++;
            if(l>=k-1) {
                maxValue = Math.max(result, maxValue);
                if(set.contains(s.charAt(l-(k-1)))) result--;
            }
        }
        return maxValue;
    }

    public static void main(String[] args) {
        System.out.println(maxVowels("leetcode", 3));
    }
}
