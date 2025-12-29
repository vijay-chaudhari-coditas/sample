//package graphs;
//
//import java.util.ArrayList;
//import java.util.LinkedList;
//import java.util.Queue;
//
//class Tuple {
//    int dist, node, stops;
//    public Tuple(int _dist, int _node, int _stops) {
//        dist = _dist;
//        node = _node;
//        stops = _stops;
//    }
//}
//
//class Pair {
//    int node, dist;
//    public Pair(int _node, int _dist) {
//       node = _node;
//       dist = _dist;
//    }
//}
//
//public class CheapestFlightWithinKStops {
//	public static int cheapestFLight(int n,int flights[][],int src,int dst,int k) {
//        int[] dist = new int[n];
//        ArrayList<ArrayList<Pair>> adj= new ArrayList<>();
//        for(int i=0;i<n;i++) {
//            adj.add(new ArrayList<Pair>());
//        }
//        for(int i=0;i<flights.length;i++) {
//            adj.get(flights[i][0]).add(new Pair(flights[i][1],flights[i][2]));
//        }
//        for(int i=0;i<n;i++) {
//            dist[i] = (int)(1e9);
//        }
//        Queue<Tuple> pq = new LinkedList<Tuple>();
//        dist[src]=0;
//        pq.add(new Tuple(0,src,0));
//        while(!pq.isEmpty()) {
//            Tuple t = pq.peek();
//            pq.remove();
//            int node = t.node;
//            int dis = t.dist;
//            int stops = t.stops;
//            if(stops > k) continue;
//            for(Pair itr: adj.get(node)) {
//                int adjNode = itr.node;
//                int wt = itr.dist;
//                if(dist[adjNode] > dis + wt && stops <=k ) {
//                    dist[adjNode] = dis + wt;
//                    pq.add(new Tuple(dist[adjNode], adjNode, stops+1));
//                }
//            }
//        }
//        if(dist[dst] == (int)1e9) return -1;
//        return dist[dst];
//    }
//	
//	public static void main(String[] args) {
//		System.out.println(cheapestFLight(4, new int[][] {{0,1,100},{1,2,100},{2,0,100},{1,3,600},{2,3,200}},0,3,1));
//	}
//}
