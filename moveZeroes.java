/*
Move Zeroes

Given an integer array nums of size N, move all 0's to the end of it while maintaining
the relative order of the non-zero elements.

Note: You must do this in-place without making a copy of the array.

Input Format
1st line contains an integer N denoting the size of the array.
2nd line contains N space-separated integers denoting elements of the array.

Output Format
Print the modified array as space-separated integers.

Example 1
Input
5
0 1 0 3 12
Output
1 3 12 0 0
Explanation
All zeroes are moved to the end while preserving relative order [1, 3, 12].

Example 2
Input
1
0
Output
0

Constraints
1 <= N <= 10^5
-2^31 <= nums[i] <= 2^31 - 1
*/

import java.io.*;
import java.util.*;

public class moveZeroes {
    static class Solution {
        public void moveZeroes(int[] nums, int n) {
            int insertPos = 0;

            // Swap non-zero elements to the front in a single pass
            for (int i = 0; i < n; i++) {
                if (nums[i] != 0) {
                    if (i != insertPos) {
                        int temp = nums[insertPos];
                        nums[insertPos] = nums[i];
                        nums[i] = temp;
                    }
                    insertPos++;
                }
            }
        }
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) {
                nums[i] = sc.nextInt();
            }

            Solution obj = new Solution();
            obj.moveZeroes(nums, n);

            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) {
                if (i > 0) sb.append(" ");
                sb.append(nums[i]);
            }
            System.out.println(sb.toString());
        }
        sc.close();
    }
}
