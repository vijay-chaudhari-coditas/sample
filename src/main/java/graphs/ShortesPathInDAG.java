//package graphs;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Stack;
//
//import jnr.ffi.Struct.int16_t;
//
//class Pair {
//	int first;
//	int second;
//	Pair(int _first, int _second) {
//	    this.first = _first;
//	    this.second = _second;
//	  }
//}
//
//public class ShortesPathInDAG {
//	public static int[] shortestPath(int N,int M, int[][] edges) {
//		List<List<Pair>> adjList = new ArrayList<List<Pair>>();
//		for(int i=0;i<N;i++) {
//			adjList.add(new ArrayList<Pair>());
//		}
//		for(int i=0;i<M;i++) {
//			int u = edges[i][0];
//			int v = edges[i][1];
//			int wt = edges[i][2];
//			adjList.get(u).add(new Pair(v, wt));
//		}
//		int[] vis = new int[N];
//		Stack<Integer> stack = new Stack<>();
//		for(int i=0;i<N;i++) {
//			if(vis[i]==0) {
//				topoSort(i, adjList, vis, stack);
//			}
//		}
//		int[] dist = new int[N];
//		for(int i=0;i<N;i++) {
//			dist[i]= (int)(1e9);
//		}
//		dist[0] = 0;
//		while(!stack.isEmpty()) {
//			int node = stack.peek();
//			stack.pop();
//			for(int i=0; i<adjList.get(node).size(); i++) {
//				int v = adjList.get(node).get(i).first;
//				int wt = adjList.get(node).get(i).second;
//				if(dist[node]+wt < dist[v]) {
//					dist[v] =  dist[node] + wt;
//				}
//			}
//		}
//		for(int i=0; i<N; i++) {
//			if(dist[i]==1e9) dist[i]=-1;
//		}
//		return dist;
//	}
//	
//	static void topoSort(int v, List<List<Pair>> adjList, int[] vis, Stack<Integer> stack) {
//		vis[v] = 1;
//		for(int i=0; i<adjList.get(v).size(); i++) {
//			int node = adjList.get(v).get(i).first;
//			if(vis[node]==0) topoSort(node, adjList, vis, stack);
//		}
//		stack.add(v);
//	}
//}
