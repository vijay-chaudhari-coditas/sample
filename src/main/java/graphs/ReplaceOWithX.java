package graphs;

public class ReplaceOWithX {
	static char[][] fill(int n, int m, char a[][]) {
		int[][] vis = new int[n][m];
		for(int i=0;i<m;i++) {
			if(a[0][i] == 'O' && vis[0][i]!=1) {
				dfs(0, i, a, vis);
			}
		}
		for(int i=0;i<n;i++) {
			if(a[i][0] == 'O' && vis[i][0]!=1) {
				dfs(i, 0, a, vis);
			}
		}
		for(int i=0;i<m;i++) {
			if(a[n-1][i] == 'O' && vis[n-1][i]!=1) {
				dfs(n-1, i, a, vis);
			}
		}
		for(int i=0;i<n;i++) {
			if(a[i][m-1] == 'O' && vis[i][m-1]!=1) {
				dfs(i, m-1, a, vis);
			}
		}
		for(int i=0;i<n;i++) {
			for(int j=0;j<m;j++) {
				if(vis[i][j]==0 && a[i][j]!='X') {
					a[i][j]='X';
				}
			}
		}
		return a;
	}
	
	static void dfs(int row, int col, char a[][], int[][] vis) {
		int m = a.length;
		int n = a[0].length;
		vis[row][col]=1;
		for(int i=-1;i<=1;i++) {
			for(int j=-1;j<=1;j++) {
				if(i!=j && i+j!=0) {
					int nRow = row+i;
					int nCol = col+j;
					if(nRow<m && nRow>=0 && nCol<n && nCol>=0
							&& vis[nRow][nCol]!=1 && a[nRow][nCol]!='X') {
						dfs(nRow, nCol, a, vis);
					}
				}
			}
		}
	}
	public static void main(String[] args) {
		char[][] a = fill(5, 4, new char[][]{{'X', 'X', 'X', 'X'}, 
		       {'X', 'O', 'X', 'X'}, 
		       {'X', 'O', 'O', 'X'}, 
		       {'X', 'O', 'O', 'X'}, 
		       {'X', 'X', 'X', 'O'}});
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[0].length;j++) {
				System.out.print(a[i][j]+ " ");
			}
			System.out.println();
		}
	}
}
