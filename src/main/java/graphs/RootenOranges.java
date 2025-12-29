//package graphs;
//
//import java.util.LinkedList;
//import java.util.Queue;
//
//class Pair {
//	int first;
//	int second;
//	int time;
//	public Pair(int first, int second, int time) {
//		this.first = first;
//		this.second = second;
//		this.time = time;
//	}
//}
//
//public class RootenOranges {
//	 public static int orangesRotting(int[][] grid) {
//		 int m = grid.length;
//		 int n = grid[0].length;
//		 Queue<Pair> queue = new LinkedList<Pair>();
//		 int[][] vis = new int[m][n];
//		 int countFresh = 0;
//		 for(int i=0;i<m;i++) {
//			 for(int j=0;j<n;j++) {
//				 if(grid[i][j]==2) {
//					 queue.add(new Pair(i, j, 0));
//					 vis[i][j]=2; 
//				 } else if(grid[i][j]==1) {
//					 countFresh++;
//				 }
//			 }
//		 }
//		 int tm=0;
//		 int cnt = 0;
//		 while(!queue.isEmpty()) {
//			 int row = queue.peek().first;
//			 int col = queue.peek().second;
//			 int t = queue.peek().time;
//			 queue.remove();
//			 tm = Math.max(tm, t);
//			 for(int i=-1;i<=1;i++) {
//				 for(int j=-1; j<=1; j++) {
//					 if(i!=j && i+j!=0) {
//						 int nRow = row + i;
//						 int nCol = col + j;
//						 if(nRow<m && nRow>=0 && nCol<n && nCol>=0 &&
//								 vis[nRow][nCol]!=2 && grid[nRow][nCol]==1) {
//							 vis[nRow][nCol]=2;
//							 queue.add(new Pair(nRow, nCol, t+1));
//							 cnt++;
//						 }
//					 }
//				 }
//			 }
//		 }
//		 if(cnt!=countFresh) return -1;
//		 return tm;
//	 }
//	 
//	 public static void main(String[] args) {
//		int[][] grid = {{2,2,0,1}};
//	 	System.out.println(orangesRotting(grid));
//	}
//}
