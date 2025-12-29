package graphs;

import jnr.ffi.Struct.int16_t;

public class NumberOfEnclaves {
	static int numberOfEnclaves(int[][] grid) {
		int n = grid.length;
		int m = grid[0].length;
		int cnt = 0;
		int[][] vis = new int[n][m];
		for(int i=0;i<m;i++) {
			if(grid[0][i] == 1 && vis[0][i]!=1) {
				dfs(0, i, grid, vis);
			}
		}
		for(int i=0;i<n;i++) {
			if(grid[i][0] == 1 && vis[i][0]!=1) {
				dfs(i, 0, grid, vis);
			}
		}
		for(int i=0;i<m;i++) {
			if(grid[n-1][i] == 1 && vis[n-1][i]!=1) {
				dfs(n-1, i, grid, vis);
			}
		}
		for(int i=0;i<n;i++) {
			if(grid[i][m-1] == 1 && vis[i][m-1]!=1) {
				dfs(i, m-1, grid, vis);
			}
		}
		for(int i=0;i<n;i++) {
			for(int j=0;j<m;j++) {
				if(vis[i][j]==0 && grid[i][j]!=0) {
					cnt++;
				}
			}
		}
		return cnt;
	}
	
	static void dfs(int row, int col, int grid[][], int[][] vis) {
		int m = grid.length;
		int n = grid[0].length;
		vis[row][col]=1;
		for(int i=-1;i<=1;i++) {
			for(int j=-1;j<=1;j++) {
				if(i!=j && i+j!=0) {
					int nRow = row+i;
					int nCol = col+j;
					if(nRow<m && nRow>=0 && nCol<n && nCol>=0
							&& vis[nRow][nCol]!=1 && grid[nRow][nCol]!=0) {
						dfs(nRow, nCol, grid, vis);
					}
				}
			}
		}
	}
	
	public static void main(String[] args) {
		System.out.println(numberOfEnclaves(new int[][]{{0, 0, 0, 1},
            {0, 1, 1, 0},
            {0, 1, 1, 0},
            {0, 0, 0, 1},
            {0, 1, 1, 0}}));
	}
}
