package twopointers.slidingwindow;

import java.util.*;

public class MinimumWindowSubstring {

    public static int findSubString(String s) {
        StringBuilder stringBuilder = new StringBuilder();
        Set<Character> set = new HashSet<>();
        for(char c: s.toCharArray()) {
            set.add(c);
        }
        set.forEach(stringBuilder::append);
        return minWindow(s, stringBuilder.toString()).length();
    }
    public static String minWindow(String str1, String str2) {

        if(str1.isEmpty() || str2.isEmpty()) return "";

        Map<Character, Integer> dicT = new HashMap<>();
        int required=0;
        for(Character c: str2.toCharArray()) {
            dicT.put(c, dicT.getOrDefault(c,0)+1);
        }
        required = dicT.size();
        Map<Character, Integer> dicS = new HashMap<>();
        int l=0, formed=0;
        int[] ans = {-1,0,0};
        for(int r=0; r<str1.length(); r++) {
            char ch = str1.charAt(r);
            dicS.put(ch, dicS.getOrDefault(ch,0)+1);
            if(dicT.containsKey(ch) && Objects.equals(dicT.get(ch), dicS.get(ch))) {
                formed++;
            }
            while (r>=l && formed==required) {
                ch = str1.charAt(l);
                if(ans[0]==-1 || ans[0] > (r-l+1)) {
                    ans[0] = r-l+1;
                    ans[1]=l;
                    ans[2]=r;
                }
                dicS.put(ch, dicS.get(ch)-1);
                if(dicT.containsKey(ch) && dicS.get(ch) < dicT.get(ch)) {
                    formed--;
                }
                l++;
            }
        }
        return ans[0]==-1?"":str1.substring(ans[1], ans[2]+1);
    }

    public static void main(String[] args) {
        System.out.println(findSubString("GEEKSGEEKSFOR"));
    }
}
