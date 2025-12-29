class TrieNode {
    TrieNode[] children;
    boolean isEndOfWord;

    public TrieNode(){
        children = new TrieNode[26];
        isEndOfWord = false;
    }
}


public class TrieExample {
    TrieNode root;
    public TrieExample() {
        root = new TrieNode();
    }

    public void insert(String word) {
        TrieNode current = root;
        for(char ch: word.toCharArray()) {
            if(current.children[ch-'a'] == null) {
                current.children[ch-'a'] = new TrieNode();
            }
            current = current.children[ch-'a'];
        }
        current.isEndOfWord=true;
    }

    public boolean search(String word) {
        TrieNode current = root;
        for(char ch: word.toCharArray()) {
            if(current.children[ch-'a'] == null) return false;
            current = current.children[ch-'a'];
        }
        return current!=null && current.isEndOfWord;
    }

    public boolean startsWith(String prefix) {
        TrieNode current = root;
        for(char ch: prefix.toCharArray()) {
            if(current.children[ch-'a']==null) return false;
            current = current.children[ch-'a'];
        }
        return true;
    }

    public static void main(String[] args) {
        TrieExample trie = new TrieExample();
        trie.insert("hello");
        trie.insert("word");

        System.out.println(trie.search("word"));
        System.out.println(trie.startsWith("hela"));
    }

}
