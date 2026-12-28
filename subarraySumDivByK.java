/*
Subarray Sums Divisible by K

Given an integer array nums of size N and an integer K, return the number of non-empty
contiguous subarrays that have a sum divisible by K.

Input Format
1st line contains two integers N and K denoting the array size and the divisor.
2nd line contains N space-separated integers denoting elements of the array.

Output Format
Print the count of non-empty subarrays whose sum is divisible by K.

Example 1
Input
6 5
4 5 0 -2 -3 1
Output
7

Explanation
The 7 subarrays with a sum divisible by 5 are:
[4, 5, 0, -2, -3, 1], [5], [5, 0], [5, 0, -2, -3], [0], [0, -2, -3], [-2, -3].

Example 2
Input
1 9
5
Output
0

Example 3
Input
3 2
-2 -4 6
Output
6

Constraints
1 <= N <= 3 * 10^4
1 <= K <= 10^4
-10^4 <= nums[i] <= 10^4
*/

import java.io.*;
import java.util.*;

public class subarraySumDivByK {
    static class Solution {
        public long subarraysDivByK(int[] nums, int k) {
            int[] freq = new int[k];
            freq[0] = 1; // Empty prefix has remainder 0

            int prefixMod = 0;
            long count = 0;

            for (int num : nums) {
                // Normalize remainder into [0, k - 1] safely for negative values and overflow
                prefixMod = (int) ((((long) prefixMod + num) % k + k) % k);
                count += freq[prefixMod];
                freq[prefixMod]++;
            }

            return count;
        }
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) {
                nums[i] = sc.nextInt();
            }

            Solution obj = new Solution();
            System.out.println(obj.subarraysDivByK(nums, k));
        }
        sc.close();
    }
}
