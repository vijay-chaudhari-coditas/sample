//package graphs;
//
//import java.util.LinkedList;
//import java.util.Queue;
//
//class Tuple {
//    int dist, row, col;
//    public Tuple(int _dist, int _row, int _col) {
//        dist = _dist;
//        row = _row;
//        col = _col;
//    }
//}
//
//public class ShortestPathInBinaryMatrix {
//	public static int shortestPathBinaryMatrix(int[][] grid) {
//        int n = grid.length;
//        int[][] dist = new int[n][n];
//        Queue<Tuple> queue = new LinkedList<Tuple>();
//        for(int i=0;i<n;i++) {
//            for(int j=0;j<n;j++) {
//                dist[i][j]=(int)1e8;
//            }
//        }
//        dist[0][0] = 1;
//        queue.add(new Tuple(1, 0, 0));
//        int[] dr = {-1,-1,-1,0,0,0,+1,+1,+1};
//        int[] dc = {-1,0,+1,-1,0,+1,-1,0,+1};
//        while(!queue.isEmpty()) {
//            Tuple t = queue.peek();
//            queue.remove();
//            int r = t.row;
//            int c = t.col;
//            int dis = t.dist;
//            for(int i=0;i<9;i++) {
//                int nRow = r + dr[i];
//                int nCol = c + dc[i];
//                System.out.println(nRow + " " + nCol + " " + dis);
//                if(nRow < n && nRow >=0 && nCol < n && nCol >=0 
//                    && grid[nRow][nCol] == 0
//                    && dist[nRow][nCol] > dis + 1) {
//                        dist[nRow][nCol] = dis + 1;
//                        if(nRow == n-1 && nCol == n-1) return dis+1;
//                        queue.add(new Tuple(dis+1, nRow, nCol));
//                }
//            }
//        }
//        return -1;
//    }
//	
//	public static void main(String[] args) {
//		System.out.println(shortestPathBinaryMatrix(new int[][] {{0,1}, {1,0}}));
//	}
//}
