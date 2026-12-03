/*
House Robber II

You are a professional robber planning to rob houses along a street. Each house has a certain
amount of money stashed. All houses at this place are arranged in a circle. That means the
first house is the neighbor of the last one. Meanwhile, adjacent houses have a security system
connected, and it will automatically contact the police if two adjacent houses were broken into
on the same night.

Given an integer array nums representing the amount of money of each house, return the maximum
amount of money you can rob tonight without alerting the police.

Input Format
1st line contains an integer N denoting the number of houses.
2nd line contains N space-separated integers denoting money in each house.

Output Format
Print a single integer denoting the maximum amount of money you can rob.

Example 1
Input
3
2 3 2
Output
3
Explanation
You cannot rob house 1 (money = 2) and then rob house 3 (money = 2), because they are adjacent houses.

Example 2
Input
4
1 2 3 1
Output
4
Explanation
Rob house 1 (money = 1) and then rob house 3 (money = 3). Total = 1 + 3 = 4.

Example 3
Input
3
1 2 3
Output
3

Constraints
1 <= N <= 100
0 <= nums[i] <= 1000
*/

import java.io.*;
import java.util.*;

public class houseRobber2 {
    static class Solution {
        public int rob(int[] nums, int n) {
            if (n == 0) return 0;
            if (n == 1) return nums[0];

            // Either exclude the last house [0..n-2] or exclude the first house [1..n-1]
            return Math.max(robRange(nums, 0, n - 2), robRange(nums, 1, n - 1));
        }

        private int robRange(int[] nums, int start, int end) {
            int prev2 = 0;
            int prev1 = 0;

            for (int i = start; i <= end; i++) {
                int current = Math.max(prev1, prev2 + nums[i]);
                prev2 = prev1;
                prev1 = current;
            }

            return prev1;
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
            System.out.println(obj.rob(nums, n));
        }
        sc.close();
    }
}
