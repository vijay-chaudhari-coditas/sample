//package graphs;
//
//import java.util.HashSet;
//import java.util.LinkedList;
//import java.util.Queue;
//import java.util.Set;
//
//class Pair {
//    String word;
//    int wt;
//    public Pair(String _word, int _wt) {
//        
//    }
//}
//
//public class WordLadderI {
//	 public static int wordLadderLength(String startWord, String targetWord, String[] wordList)
//	    {
//	        Set<String> set = new HashSet<String>();
//	        for(String word: wordList) {
//	            set.add(word);
//	        }
//	        Queue<Pair> queue = new LinkedList<Pair>();
//	        queue.add(new Pair(startWord,1));
//	        set.remove(startWord);
//	        while(!queue.isEmpty()) {
//	            String word = queue.peek().word;
//	            int step = queue.peek().wt;
//	            queue.remove();
//	            if(word.equals(targetWord) == true) return step;
//	            for(int i=0;i<word.length();i++) {
//	                for(char ch = 'a'; ch<='z'; ch++) {
//	                    char[] replacedCharArray = word.toCharArray();
//	                    replacedCharArray[i] = ch;
//	                    String replacedWord = new String(replacedCharArray);
//	                    if(set.contains(replacedWord) == true) {
//	                        set.remove(replacedWord);
//	                        queue.add(new Pair(replacedWord, step+1));
//	                    }
//	                }
//	            }
//	        }
//	        return 0;
//	    }
//	 
//	 public static void main(String[] args) {
////		System.out.println(wordLadderLength("der", "dfs", new String{"des","der","dfr","dgt","dfs"}));
//	}
//}
