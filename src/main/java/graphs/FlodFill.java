package graphs;

//import jakarta.persistence.Column;
//import jnr.ffi.Struct.int16_t;

public class FlodFill {
	public static void dfs(int row, int col, int[][] image, int colour, int oldColor) {
		int m = image.length;
		int n = image[0].length;
		image[row][col]=colour;
		for(int i=-1;i<=1;i++) {
			for(int j=-1;j<=1;j++) {
				if(i!=j && i+j!=0) {
					int nrow = row+i;
					int ncol = col+j;
					if(nrow<m && nrow>=0 && ncol<n && ncol>=0 && 
							image[nrow][ncol]!=colour && image[nrow][ncol]==oldColor) {
						dfs(nrow, ncol, image, colour, oldColor);
					}
				}
			}
		}
	}
	
	public static int[][] floodFill(int[][] image, int sr, int sc, int newColor)
    {
        dfs(sr, sc, image, newColor, image[sr][sc]);
        return image;
    }
	
	public static void main(String[] args) {
		int[][] image = {{2,1,2,1,3},{2,3,3,3,2},{2,3,1,3,2}, {1,2,3,2,2}};
		floodFill(image, 0, 0, 1);
		for(int i=0; i<image.length;i++) {
			for(int j=0; j<image[0].length; j++) {
				System.out.println(image[i][j]+ " " );
			}
			System.out.println();
		}
	}
}
