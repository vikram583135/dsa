/*
Contiguous Array

Given a binary array nums of size N, return the maximum length of a contiguous subarray
with an equal number of 0 and 1.

Input Format
1st line contains an integer N denoting the size of the array.
2nd line contains N space-separated binary integers (0 or 1).

Output Format
Print a single integer denoting the maximum length of a balanced contiguous subarray.

Example 1
Input
2
0 1
Output
2
Explanation
[0, 1] is the longest contiguous subarray with an equal number of 0 and 1.

Example 2
Input
3
0 1 0
Output
2
Explanation
[0, 1] (or [1, 0]) is the longest contiguous subarray with equal numbers of 0 and 1.

Example 3
Input
7
0 1 0 1 1 1 0
Output
4
Explanation
[0, 1, 0, 1] has length 4 with two 0's and two 1's.

Constraints
1 <= N <= 10^5
nums[i] is either 0 or 1.
*/

import java.io.*;
import java.util.*;

public class findMaxLength {
    static class Solution {
        public int findMaxLength(int[] nums, int n) {
            // Map running balance (0 -> -1, 1 -> +1) to its earliest seen index
            Map<Integer, Integer> firstIndex = new HashMap<>();
            firstIndex.put(0, -1);

            int balance = 0;
            int maxLen = 0;

            for (int i = 0; i < n; i++) {
                balance += (nums[i] == 1) ? 1 : -1;

                if (firstIndex.containsKey(balance)) {
                    maxLen = Math.max(maxLen, i - firstIndex.get(balance));
                } else {
                    firstIndex.put(balance, i);
                }
            }

            return maxLen;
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
            System.out.println(obj.findMaxLength(nums, n));
        }
        sc.close();
    }
}
