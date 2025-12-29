package graphs.revisited;

import java.util.*;

public class BFS {

    public static void bfs(List<List<Integer>> adjList) {
        int size = adjList.size();
        int[] vis = new int[10];
        Queue<Integer> queue = new LinkedList<>();
        vis[0]=1;
        queue.add(0);
        while(!queue.isEmpty()) {
            int node = queue.poll();
            for(int v: adjList.get(node)) {
                if(vis[v] == 0) {
                    System.out.print(v + " ");
                    vis[v] = 1;
                    queue.add(v);
                }
            }
        }

    }

    public static void dfs(List<List<Integer>> adjList) {
        Stack<Integer> stack = new Stack<>();
        int[] vis = new int[adjList.size()];
        for(int i=0; i<adjList.size(); i++) {
            if(vis[i]==0) {
                stack.push(i);
                while(!stack.isEmpty()) {
                    int current = stack.pop();
                    System.out.println(current);
                    vis[current] = 1;
                    for(int node: adjList.get(current)){
                        if(vis[node-1] == 0) {
                            stack.push(node);
                        }
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        List<List<Integer>> adjList = new ArrayList<>();
        adjList.add(Arrays.asList(1,2));
        adjList.add(Arrays.asList(2,3));
//        adjList.add(Arrays.asList(1,2));
//        adjList.add(Arrays.asList(3,4));
//        adjList.add(Arrays.asList(5,6));
//        adjList.add(List.of(9));
//        adjList.add(new ArrayList<>());
//        adjList.add(new ArrayList<>());
//        adjList.add(Arrays.asList(7,8));
//        adjList.add(new ArrayList<>());
//        adjList.add(new ArrayList<>());

        dfs(adjList);
    }
}
