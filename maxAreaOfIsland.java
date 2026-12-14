/*
Max Area of Island

You are given an m x n binary matrix grid. An island is a group of 1's (representing land)
connected 4-directionally (horizontal or vertical). You may assume all four edges of the grid
are surrounded by water.

The area of an island is the number of cells with a value 1 in the island.
Return the maximum area of an island in grid. If there is no island, return 0.

Input Format
1st line contains two space-separated integers M and N denoting rows and columns.
Next M lines contain N space-separated integers (0 or 1) representing the grid.

Output Format
Print a single integer denoting the maximum area of an island.

Example 1
Input
4 5
1 1 0 0 0
1 1 0 0 0
0 0 1 0 0
0 0 0 1 1
Output
4
Explanation
The largest island (top-left) has area 4.

Example 2
Input
1 8
0 0 0 0 0 0 0 0
Output
0

Constraints
1 <= M, N <= 50
grid[i][j] is either 0 or 1.
*/

import java.io.*;
import java.util.*;

public class maxAreaOfIsland {
    static class Solution {
        public int maxAreaOfIsland(int[][] grid, int m, int n) {
            if (grid == null || m == 0 || n == 0) return 0;

            int maxArea = 0;
            for (int r = 0; r < m; r++) {
                for (int c = 0; c < n; c++) {
                    if (grid[r][c] == 1) {
                        maxArea = Math.max(maxArea, dfsArea(grid, r, c, m, n));
                    }
                }
            }

            return maxArea;
        }

        private int dfsArea(int[][] grid, int r, int c, int m, int n) {
            if (r < 0 || r >= m || c < 0 || c >= n || grid[r][c] != 1) {
                return 0;
            }

            // Sink visited land cell in-place
            grid[r][c] = 0;

            return 1 + dfsArea(grid, r + 1, c, m, n)
                     + dfsArea(grid, r - 1, c, m, n)
                     + dfsArea(grid, r, c + 1, m, n)
                     + dfsArea(grid, r, c - 1, m, n);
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
            System.out.println(obj.maxAreaOfIsland(grid, m, n));
        }
        sc.close();
    }
}
