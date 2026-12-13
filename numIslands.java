/*
Number of Islands

Given an m x n 2D binary grid which represents a map of '1's (land) and '0's (water),
return the number of islands.

An island is surrounded by water and is formed by connecting adjacent lands horizontally or vertically.
You may assume all four edges of the grid are all surrounded by water.

Input Format
1st line contains two space-separated integers M and N denoting rows and columns.
Next M lines contain strings (or space-separated chars) of length N with '0' and '1'.

Output Format
Print a single integer denoting the number of islands.

Example 1
Input
4 5
11110
11010
11000
00000
Output
1

Example 2
Input
4 5
11000
11000
00100
00011
Output
3

Constraints
1 <= M, N <= 300
grid[i][j] is '0' or '1'.
*/

import java.io.*;
import java.util.*;

public class numIslands {
    static class Solution {
        public int numIslands(char[][] grid, int m, int n) {
            if (grid == null || m == 0 || n == 0) return 0;

            int islands = 0;
            for (int r = 0; r < m; r++) {
                for (int c = 0; c < n; c++) {
                    if (grid[r][c] == '1') {
                        islands++;
                        dfsSink(grid, r, c, m, n);
                    }
                }
            }

            return islands;
        }

        private void dfsSink(char[][] grid, int r, int c, int m, int n) {
            if (r < 0 || r >= m || c < 0 || c >= n || grid[r][c] != '1') {
                return;
            }

            // Mark visited in-place by sinking land to water
            grid[r][c] = '0';

            dfsSink(grid, r + 1, c, m, n);
            dfsSink(grid, r - 1, c, m, n);
            dfsSink(grid, r, c + 1, m, n);
            dfsSink(grid, r, c - 1, m, n);
        }
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int m = sc.nextInt();
            int n = sc.nextInt();
            char[][] grid = new char[m][n];
            for (int i = 0; i < m; i++) {
                String row = sc.next();
                for (int j = 0; j < n; j++) {
                    grid[i][j] = row.charAt(j);
                }
            }

            Solution obj = new Solution();
            System.out.println(obj.numIslands(grid, m, n));
        }
        sc.close();
    }
}
