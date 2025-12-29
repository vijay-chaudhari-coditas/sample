//package graphs;
//
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//import java.util.PriorityQueue;
//
//import jnr.ffi.Struct.int16_t;
//
//class Pair {
//	int dist;
//	int node;
//	public Pair(int _dist, int _node) {
//		dist = _dist;
//		node = _node;
//	}
//}
//
//public class NewtorkDelay {
//	public static int networkDelayTime(int[][] times, int n, int k) {
//		int min = -1;
//		int[] dist = new int[n+1];
//		PriorityQueue<Pair> pq = new PriorityQueue<Pair>((x, y) -> x.dist - y.dist);
//		Map<Integer, ArrayList<ArrayList<Integer>>> map = new HashMap<Integer, ArrayList<ArrayList<Integer>>>();
//		for(int[] arr: times) {
//			if(map.containsKey(arr[0])) {
//				ArrayList<ArrayList<Integer>> list = map.get(arr[0]);
//				ArrayList<Integer> ll = new ArrayList<>();
//				ll.add(arr[2]);
//				ll.add(arr[1]);
//				list.add(ll);
//				map.put(arr[0], list);
//			} else {
//				ArrayList<ArrayList<Integer>> list = new ArrayList<ArrayList<Integer>>();
//				ArrayList<Integer> ll = new ArrayList<>();
//				ll.add(arr[2]);
//				ll.add(arr[1]);
//				list.add(ll);
//				map.put(arr[0], list);
//			}
//		}
//		for(int i=0;i<=n;i++) dist[i]=(int)1e9;
//		dist[k]=0;
//		pq.add(new Pair(0, k));
//		while(!pq.isEmpty()) {
//			int node = pq.peek().node;
//			int dis = pq.peek().dist;
//			pq.remove();
//			if(map.get(node)!=null) {
//				for(int i=0; i<map.get(node).size(); i++) {
//					int adjNode = map.get(node).get(i).get(1);
//					int adjWt = map.get(node).get(i).get(0);
//					if(dis + adjWt < dist[adjNode]) {
//						dist[adjNode] = dis + adjWt;
//						pq.add(new Pair(dist[adjNode], adjNode));
//					}
//				}
//			}
//		}
//		int cnt = 0;
//		for(int nn:dist) {
//			if(nn != (int)1e9) {
//				if(nn > min) min = nn;
//			} else cnt++;
//		}
//		if(cnt > 1) return -1;
//		return min;
//	}
//	
//	public static void main(String[] args) {
//		System.out.println(networkDelayTime(new int[][] {{1,2,1}, {2,3,2}, {1,3,1}}, 3, 2));
//	}
//}
