//package graphs;
//
//import java.util.LinkedList;
//import java.util.Queue;
//
//class Pair {
//	int first;
//	int second;
//	public Pair(int first, int second) {
//		this.first = first;
//		this.second = second;
//	}
//}
//
//public class NumberOfIslands {
//	
//	public static void bfs(int ro, int co, char[][] grid, int[][] visited) {
//		visited[ro][co]=1;
//		Queue<Pair> queue = new LinkedList<Pair>();
//		queue.add(new Pair(ro, co));
//		int m = grid.length;
//		int n = grid[0].length;
//		while(!queue.isEmpty()) {
//			int row = queue.peek().first;
//			int col = queue.peek().second;
//			queue.remove();
//			for(int i=-1;i<=1;i++) {
//				for(int j=-1;j<=1;j++) {
//					if(i!=j && i+j!=0) {
//						int nrow = row + i;
//						int ncol = col + j;
//						if(nrow < m && nrow >=0 && ncol < n && ncol >= 0
//								&& visited[nrow][ncol]==0 && grid[nrow][ncol]=='1') {
//							visited[nrow][ncol]=1;
//							queue.add(new Pair(nrow, ncol));
//						}
//					}
//				}
//			}
//		}
//	}
//	
//	public static int numIslands(char[][] grid) {
//        int m = grid.length;
//        int n = grid[0].length;
//        int[][] visited = new int[m][n];
//        int count = 0;
//        for(int row=0;row<m;row++) {
//        	for(int col=0;col<n;col++) {
//        		if(visited[row][col]!=1 && grid[row][col]=='1') {
//        			count++;
//        			bfs(row, col, grid, visited);
//        		}
//        	}
//        }
//        return count;
//    }
//	
//	public static void main(String[] args) {
//		char[][] grid = {{'1','1','1','1','0'}, {'1','1','0','1','0'},
//				{'1','1','0','0','0'}, {'0','0','0','0','0'}};
//		System.out.println(numIslands(grid));
//	}
//}
