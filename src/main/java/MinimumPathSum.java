public class MinimumPathSum {
    public static int minPathSum(int[][] grid) {
        return solve(grid, 0, 0, 0);
    }

    public static int solve(int[][] grid, int i, int j, int sum) {
        if(i==grid[0].length-1 && j==grid.length-1) {
            return sum;
        }
        return Math.min(solve(grid, i+1, j, sum+grid[i][j]), solve(grid, i, j+1, sum+grid[i][j]));
    }

    public static void main(String[] args) {
        int[][] arr = {{1,3,1},{1,5,1},{4,2,1}};
        System.out.println(minPathSum(arr));
    }
}
