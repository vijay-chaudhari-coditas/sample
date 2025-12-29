package graphs.v1;


import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/*
* Input: grid[][] = [['L', 'L', 'W', 'W', 'W'], ['W', 'L', 'W', 'W', 'L'], ['L', 'W', 'W', 'L', 'L'], ['W', 'W', 'W', 'W', 'W'], ['L', 'W', 'L', 'L', 'W']]
Output: 4
*
* Input: grid[][] = [['W', 'L', 'L', 'L', 'W', 'W', 'W'], ['W', 'W', 'L', 'L', 'W', 'L', 'W']]
Output: 2
* */
public class CountIslands {
    public static int countIslands(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] visited = new boolean[n][m];
        int count = 0;

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(grid[i][j] == 1 && !visited[i][j]) {
                    List<int[]> group = new ArrayList<>();
                    dfsCollectGroup(i, j, grid, visited, group);

                    if(isBeautiful(group, grid)) {
                        count++;
                    }
                }
            }
        }

        return count;
    }

    private static void dfsCollectGroup(int row, int col, int[][] grid, boolean[][] visited, List<int[]> group) {
        int n = grid.length;
        int m = grid[0].length;

        visited[row][col] = true;
        group.add(new int[]{row, col});

        int[] dRow = {-1, 1, 0, 0};
        int[] dCol = {0, 0, -1, 1};

        for(int d = 0; d < 4; d++) {
            int newRow = row + dRow[d];
            int newCol = col + dCol[d];
            if(inBounds(newRow, newCol, n, m) && grid[newRow][newCol] == 1 && !visited[newRow][newCol]) {
                dfsCollectGroup(newRow, newCol, grid, visited, group);
            }
        }
    }

    private static boolean isBeautiful(List<int[]> group, int[][] grid) {
        Set<String> groupSet = new HashSet<>();
        for (int[] cell : group) {
            groupSet.add(cell[0] + "," + cell[1]);
        }

        int[] diagRow = {-1, -1, 1, 1};
        int[] diagCol = {-1, 1, -1, 1};
        int n = grid.length;
        int m = grid[0].length;

        for (int[] cell : group) {
            int row = cell[0];
            int col = cell[1];
            for (int d = 0; d < 4; d++) {
                int newRow = row + diagRow[d];
                int newCol = col + diagCol[d];
                if (inBounds(newRow, newCol, n, m) && grid[newRow][newCol] == 1) {
                    String key = newRow + "," + newCol;
                    if (!groupSet.contains(key)) {
                        return false; // Diagonal 1 found that's not part of the group
                    }
                }
            }
        }
        return true;
    }

    private static boolean inBounds(int i, int j, int n, int m) {
        return i >= 0 && i < n && j >= 0 && j < m;
    }

    public static void main(String[] args) {
        System.out.println(countIslands(new int[][]{{1,0,1,1},{0,0,1,0},{1,0,1,1},{1,0,1,0}}));
    }

}
