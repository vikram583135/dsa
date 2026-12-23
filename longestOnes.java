/*
Max Consecutive Ones III

Given a binary array nums of size N and an integer K, return the maximum number of consecutive 1's
in the array if you can flip at most K 0's.

Input Format
1st line contains an integer N denoting the size of the array.
2nd line contains N space-separated binary integers (0 or 1).
3rd line contains an integer K denoting the maximum number of 0's that can be flipped.

Output Format
Print a single integer denoting the maximum length of consecutive 1's after at most K flips.

Example 1
Input
11
1 1 1 0 0 0 1 1 1 1 0
2
Output
6
Explanation
Flipping two 0's at indices 5 and 10 yields [1,1,1,0,0,1,1,1,1,1,1] with length 6.

Example 2
Input
19
0 0 1 1 0 0 1 1 1 0 1 1 0 0 0 1 1 1 1
3
Output
10
Explanation
Flipping three 0's yields a longest window of 10 consecutive 1's.

Example 3
Input
4
0 0 0 0
0
Output
0

Constraints
1 <= N <= 10^5
nums[i] is either 0 or 1.
0 <= K <= N
*/

import java.io.*;
import java.util.*;

public class longestOnes {
    static class Solution {
        public int longestOnes(int[] nums, int n, int k) {
            int left = 0;
            int zeroes = 0;
            int maxLen = 0;

            for (int right = 0; right < n; right++) {
                if (nums[right] == 0) {
                    zeroes++;
                }

                // Shrink window from the left until it holds at most k zeroes
                while (zeroes > k) {
                    if (nums[left] == 0) {
                        zeroes--;
                    }
                    left++;
                }

                maxLen = Math.max(maxLen, right - left + 1);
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
            int k = sc.nextInt();

            Solution obj = new Solution();
            System.out.println(obj.longestOnes(nums, n, k));
        }
        sc.close();
    }
}
