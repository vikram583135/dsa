/*
Split Array Largest Sum

Given an integer array nums of size N and an integer K, split nums into K non-empty subarrays
such that the largest sum of any subarray is minimized.

Return the minimized largest sum of the split.
A subarray is a contiguous part of the array.

Input Format
1st line contains an integer N denoting the size of the array.
2nd line contains N space-separated integers denoting elements of the array.
3rd line contains an integer K denoting the number of subarrays.

Output Format
Print a single integer denoting the minimized largest subarray sum.

Example 1
Input
5
7 2 5 10 8
2
Output
18
Explanation
The best way is to split nums into [7, 2, 5] and [10, 8], where the largest sum among the two subarrays is only 18.

Example 2
Input
5
1 2 3 4 5
2
Output
9
Explanation
Split into [1, 2, 3] and [4, 5] with max sum 9.

Constraints
1 <= N <= 1000
0 <= nums[i] <= 10^6
1 <= K <= min(50, N)
*/

import java.io.*;
import java.util.*;

public class splitArrayLargestSum {
    static class Solution {
        public int splitArray(int[] nums, int k) {
            long low = 0;
            long high = 0;
            for (int num : nums) {
                low = Math.max(low, num); // At minimum, largest subarray must hold the largest element
                high += num;              // At maximum, 1 subarray holds the entire array
            }

            long ans = high;
            while (low <= high) {
                long mid = low + (high - low) / 2;

                if (canSplit(nums, k, mid)) {
                    ans = mid;
                    high = mid - 1; // Try a smaller maximum subarray sum
                } else {
                    low = mid + 1;  // Need a larger maximum subarray sum
                }
            }

            return (int) ans;
        }

        private boolean canSplit(int[] nums, int k, long maxAllowed) {
            int subarrays = 1;
            long currentSum = 0;

            for (int num : nums) {
                if (currentSum + num > maxAllowed) {
                    subarrays++;
                    currentSum = num;
                    if (subarrays > k) return false;
                } else {
                    currentSum += num;
                }
            }

            return subarrays <= k;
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
            int k = sc.nextInt();

            Solution obj = new Solution();
            System.out.println(obj.splitArray(nums, k));
        }
        sc.close();
    }
}
