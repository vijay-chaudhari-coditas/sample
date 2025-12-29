package graphs.v1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;

class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
public class CloneGraph {
    public static Node cloneGraph(Node node) {
        return dfs(node, new int[101]);
    }

    public static Node dfs(Node node, int[] vis) {
        if(vis[node.val] == 1) return node;

        Node clone = new Node(node.val);
        vis[clone.val]=1;

        for(Node adj: node.neighbors) {
            clone.neighbors.add(dfs(adj, vis));
        }
        return clone;
    }

    public static void main(String[] args) {
        Node node2 = new Node(2);
        Node node4 = new Node(4);
        Node node3 = new Node(3);
        Node node1 = new Node(1);
        node1.neighbors = Arrays.asList(node2, node4);
        node2.neighbors = Arrays.asList(node1, node3);
        node3.neighbors = Arrays.asList(node2, node4);
        node4.neighbors = Arrays.asList(node1, node3);
        cloneGraph(node1);
    }
}
