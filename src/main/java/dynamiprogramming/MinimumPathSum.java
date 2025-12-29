package dynamiprogramming;

public class MinimumPathSum {


    public static int minPathSum(int[][] grid) {
        int[][] memo = new int[grid.length][grid[0].length];
        for(int i=0; i< grid.length; i++) {
            for(int j=0; j<grid[0].length; j++) {
                memo[i][j] = -1;
            }
        }
        return solve(0,0,grid, memo);
    }

    public static int solve(int i, int j, int[][]grid, int[][] memo) {
        if(i >= grid.length || j >= grid[0].length) return Integer.MAX_VALUE;
        if(i==grid.length-1 && j==grid[0].length-1) return memo[i][j] = grid[i][j];
        if(memo[i][j]==-1) {
           memo[i][j] = Math.min(solve(i + 1, j, grid, memo), solve(i, j + 1, grid, memo)) + grid[i][j];
        }
        return memo[i][j];
    }

    public static void main(String[] args) {
        System.out.println(minPathSum(new int[][]{{1,2,3},{4,5,6}}));
    }

}
