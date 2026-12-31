/*
Search a 2D Matrix II

Write an efficient algorithm that searches for a value target in an M x N integer matrix.
This matrix has the following properties:
- Integers in each row are sorted in ascending order from left to right.
- Integers in each column are sorted in ascending order from top to bottom.

Input Format
1st line contains three integers M, N, and target.
Next M lines each contain N space-separated integers representing the matrix.

Output Format
Print "true" if target exists in the matrix, otherwise "false".

Example 1
Input
5 5 5
1 4 7 11 15
2 5 8 12 19
3 6 9 16 22
10 13 14 17 24
18 21 23 26 30
Output
true

Example 2
Input
5 5 20
1 4 7 11 15
2 5 8 12 19
3 6 9 16 22
10 13 14 17 24
18 21 23 26 30
Output
false

Example 3
Input
1 1 7
7
Output
true

Constraints
1 <= M, N <= 300
-10^9 <= matrix[i][j], target <= 10^9
*/

import java.io.*;
import java.util.*;

public class search2DMatrix2 {
    static class Solution {
        public boolean searchMatrix(int[][] matrix, int target) {
            int m = matrix.length;
            int n = matrix[0].length;

            // Start from top-right corner: eliminate a full row or column each step
            int row = 0;
            int col = n - 1;

            while (row < m && col >= 0) {
                int val = matrix[row][col];
                if (val == target) {
                    return true;
                } else if (val > target) {
                    col--; // Current column's remaining elements are all > target
                } else {
                    row++; // Current row's remaining elements are all < target
                }
            }

            return false;
        }
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int m = sc.nextInt();
            int n = sc.nextInt();
            int target = sc.nextInt();
            int[][] matrix = new int[m][n];
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    matrix[i][j] = sc.nextInt();
                }
            }

            Solution obj = new Solution();
            System.out.println(obj.searchMatrix(matrix, target));
        }
        sc.close();
    }
}
