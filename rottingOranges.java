/*
Rotting Oranges

You are given an m x n grid where each cell can have one of three values:
- 0 representing an empty cell,
- 1 representing a fresh orange, or
- 2 representing a rotten orange.

Every minute, any fresh orange that is 4-directionally adjacent to a rotten orange becomes rotten.
Return the minimum number of minutes that must elapse until no cell has a fresh orange.
If this is impossible, return -1.

Input Format
1st line contains two space-separated integers M and N denoting rows and columns.
Next M lines contain N space-separated integers (0, 1, or 2) representing the grid.

Output Format
Print a single integer denoting the minimum minutes elapsed, or -1 if impossible.

Example 1
Input
3 3
2 1 1
1 1 0
0 1 1
Output
4

Example 2
Input
3 3
2 1 1
0 1 1
1 0 1
Output
-1
Explanation
The orange in the bottom left corner (row 2, column 0) is never rotten because rotting only happens 4-directionally.

Example 3
Input
1 2
0 2
Output
0
Explanation
Since there are already no fresh oranges at minute 0, the answer is just 0.

Constraints
1 <= M, N <= 10
grid[i][j] is 0, 1, or 2.
*/

import java.io.*;
import java.util.*;

public class rottingOranges {
    static class Solution {
        public int orangesRotting(int[][] grid, int m, int n) {
            Queue<int[]> queue = new LinkedList<>();
            int freshCount = 0;

            // Enqueue all initially rotten oranges for multi-source BFS
            for (int r = 0; r < m; r++) {
                for (int c = 0; c < n; c++) {
                    if (grid[r][c] == 2) {
                        queue.offer(new int[]{r, c});
                    } else if (grid[r][c] == 1) {
                        freshCount++;
                    }
                }
            }

            if (freshCount == 0) return 0;

            int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
            int minutes = 0;

            while (!queue.isEmpty() && freshCount > 0) {
                int size = queue.size();
                minutes++;

                for (int i = 0; i < size; i++) {
                    int[] curr = queue.poll();
                    for (int[] d : dirs) {
                        int nr = curr[0] + d[0];
                        int nc = curr[1] + d[1];
                        if (nr >= 0 && nr < m && nc >= 0 && nc < n && grid[nr][nc] == 1) {
                            grid[nr][nc] = 2;
                            freshCount--;
                            queue.offer(new int[]{nr, nc});
                        }
                    }
                }
            }

            return freshCount == 0 ? minutes : -1;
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
            System.out.println(obj.orangesRotting(grid, m, n));
        }
        sc.close();
    }
}
