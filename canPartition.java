/*
Partition Equal Subset Sum

Given an integer array nums of size N, return true if you can partition the array into two subsets
such that the sum of the elements in both subsets is equal or false otherwise.

Input Format
1st line contains an integer N denoting the size of the array.
2nd line contains N space-separated integers denoting elements of the array.

Output Format
Print true if the array can be partitioned into two equal-sum subsets, otherwise false.

Example 1
Input
4
1 5 11 5
Output
true
Explanation
The array can be partitioned as [1, 5, 5] and [11].

Example 2
Input
4
1 2 3 5
Output
false
Explanation
The array cannot be partitioned into equal sum subsets.

Constraints
1 <= N <= 200
1 <= nums[i] <= 100
*/

import java.io.*;
import java.util.*;

public class canPartition {
    static class Solution {
        public boolean canPartition(int[] nums, int n) {
            int totalSum = 0;
            for (int num : nums) {
                totalSum += num;
            }

            // An odd total sum cannot be split into two equal integer subsets
            if (totalSum % 2 != 0) {
                return false;
            }

            int target = totalSum / 2;
            boolean[] dp = new boolean[target + 1];
            dp[0] = true;

            for (int num : nums) {
                // Iterate backward to prevent reusing the same element multiple times (0/1 knapsack)
                for (int s = target; s >= num; s--) {
                    if (dp[s - num]) {
                        dp[s] = true;
                    }
                }
                if (dp[target]) {
                    return true;
                }
            }

            return dp[target];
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
            System.out.println(obj.canPartition(nums, n));
        }
        sc.close();
    }
}
