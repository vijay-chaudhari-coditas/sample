//package graphs;
//
//import java.util.ArrayList;
//import java.util.HashSet;
//
//import jnr.ffi.Struct.int16_t;
//
//class Pair {
//	int first;
//	int second;
//	public Pair(int first, int second) {
//		this.first = first;
//		this.second = second;
//	}
//}
//public class NumberIfDistinctIsland {
//	static int countDistinctIslands(int[][] grid) {
//        int n = grid.length;
//        int m = grid[0].length;
//        int[][] vis = new int[n][m];
//        HashSet<ArrayList<String>> set = new HashSet<>();
//        for(int i=0;i<n;i++) {
//        	for(int j=0;j<m;j++) {
//        		if(vis[i][j]!=1 && grid[i][j]==1) {
//        			ArrayList<String> list = new ArrayList<>();
//        			dfs(i, j, grid, vis, list, i, j);
//        			set.add(list);
//        		}
//        	}
//        }
//        return set.size();
//    }
//	
//	static void dfs(int row, int col, int[][] grid, int[][] vis, ArrayList<String> list, int row0, int col0) {
//		vis[row][col]=1;
//		list.add(toString(row-row0, col-col0));
//		int m=grid.length;
//		int n=grid[0].length;
//		int[] delrow = {-1,0,+1,0};
//		int[] delcol = {0,-1,0,+1};
//		for(int i=0;i<4;i++) {
//			int nRow = row+delrow[i];
//			int nCol = col+delcol[i];
//			if(nRow<m && nRow>=0 && nCol<n && nCol >=0
//					&& vis[nRow][nCol]!=1 && grid[nRow][nCol]==1) {
//				dfs(nRow, nCol, grid, vis, list, row0, col0);
//			}
//		}
//	}
//	
//	private static String toString(int r, int c) {
//		return Integer.toString(r) + " " + Integer.toString(c);
//	}
//	
//	public static void main(String[] args) {
//		System.out.println(countDistinctIslands(new int[][]{{1, 1, 0, 1, 1},
//            {1, 0, 0, 0, 0},
//            {0, 0, 0, 0, 1},
//            {1, 1, 0, 1, 1}}));
//	}
//}
