//package graphs;
//
//import java.util.LinkedList;
//import java.util.Queue;
//
//class Pair {
//	int first;
//	int second;
//	int dist;
//
//	public Pair(int first, int second, int dist) {
//		this.first = first;
//		this.second = second;
//		this.dist = dist;
//	}
//}
//
//public class ZeroOneMatrix {
//	public static int[][] nearest(int[][] grid) {
//		int m = grid.length;
//		int n = grid[0].length;
//		int[][] res = new int[m][n];
//		int[][] vis = new int[m][n];
//		Queue<Pair> queue = new LinkedList<>();
//		for(int i=0;i<m;i++) {
//			for(int j=0;j<n;j++) {
//				if(grid[i][j]==1) {
//					vis[i][j]=1;
//					queue.add(new Pair(i, j, 0));
//				}
//			}
//		}
//		while(!queue.isEmpty()) {
//			int row = queue.peek().first;
//			int col = queue.peek().second;
//			int dist = queue.peek().dist;
//			res[row][col]=dist;
//			queue.remove();
//			for(int i=-1;i<=1;i++) {
//				for(int j=-1;j<=1;j++) {
//					if(i!=j && i+j!=0) {
//						int nRow = row+i;
//						int nCol = col+j;
//						if(nRow<m && nRow>=0 && nCol<n && nCol>=0
//								&&vis[nRow][nCol]!=1 && grid[nRow][nCol]==0) {
//							vis[nRow][nCol]=1;
//							queue.add(new Pair(nRow, nCol, dist+1));
//						}
//					}
//				}
//			}
//		}
//		return res;
//	}
//	
//	public static void main(String[] args) {
//		int[][] res = nearest(new int[][]{{1,0,1},{1,1,0},{1,0,0}});
//		for(int i=0;i<res.length;i++) {
//			for(int j=0;j<res[0].length;j++) {
//				System.out.print(res[i][j]+ " ");
//			}
//			System.out.println();
//		}
//	}
//}
