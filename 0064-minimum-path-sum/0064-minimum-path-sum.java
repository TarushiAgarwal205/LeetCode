// class Solution {
//     public int minPathSum(int[][] grid) {

//         int m = grid.length;
//         int n = grid[0].length;

//         return helper(grid, m - 1, n - 1);

//         
//     }

//     public int helper(int[][] grid, int i, int j) {

//         if (i < 0 || j < 0) {
//             return 1000000000;
//         }

//         if (i == 0 && j == 0) {
//             return grid[i][j];
//         }

//         int up = grid[i][j] + helper(grid, i - 1, j);

//         int left = grid[i][j] + helper(grid, i, j - 1);

//         return Math.min(up, left);
//     }
// }
import java.util.*;

class Solution {
    public int minPathSum(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];

        for (int[] temp : dp) {
            Arrays.fill(temp, -1);
        }

        int ans = helper(grid, m - 1, n - 1, dp);

        return ans;
    }

    public int helper(int[][] grid, int i, int j, int[][] dp) {

        if (i < 0 || j < 0) {
            return 1000000000;
        }

        if (i == 0 && j == 0) {
            return grid[i][j];
        }

        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        int up = grid[i][j] + helper(grid, i - 1, j, dp);

        int left = grid[i][j] + helper(grid, i, j - 1, dp);

        return dp[i][j] = Math.min(up, left);
    }
}