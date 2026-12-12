/*
Minimum Path Sum

Given an m x n grid filled with non-negative numbers, find a path from top left to bottom right,
which minimizes the sum of all numbers along its path.

Note: You can only move either down or right at any point in time.

Input Format
1st line contains two space-separated integers M and N denoting rows and columns.
Next M lines contain N space-separated non-negative integers representing the grid.

Output Format
Print a single integer denoting the minimum path sum from top-left to bottom-right.

Example 1
Input
3 3
1 3 1
1 5 1
4 2 1
Output
7
Explanation
Because the path 1 -> 3 -> 1 -> 1 -> 1 minimizes the sum (1+3+1+1+1 = 7).

Example 2
Input
2 3
1 2 3
4 5 6
Output
12
Explanation
Path: 1 -> 2 -> 3 -> 6 = 12.

Constraints
1 <= M, N <= 200
0 <= grid[i][j] <= 200
*/

import java.io.*;
import java.util.*;

public class minPathSum {
    static class Solution {
        public int minPathSum(int[][] grid, int m, int n) {
            int[] dp = new int[n];
            dp[0] = grid[0][0];

            // Initialize first row prefix sums
            for (int j = 1; j < n; j++) {
                dp[j] = dp[j - 1] + grid[0][j];
            }

            // Transition row by row using 1D rolling DP
            for (int i = 1; i < m; i++) {
                dp[0] += grid[i][0];
                for (int j = 1; j < n; j++) {
                    dp[j] = grid[i][j] + Math.min(dp[j], dp[j - 1]);
                }
            }

            return dp[n - 1];
        }
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int m = sc.nextInt();
            int n = sc.nextInt();
            int[][] grid = new int[m][n];
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    grid[i][j] = sc.nextInt();
                }
            }

            Solution obj = new Solution();
            System.out.println(obj.minPathSum(grid, m, n));
        }
        sc.close();
    }
}
