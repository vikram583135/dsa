/*
First Missing Positive

Given an unsorted integer array nums of size N, return the smallest missing positive integer.
You must implement an algorithm that runs in O(N) time and uses O(1) auxiliary space.

Input Format
1st line contains an integer N denoting the size of the array.
2nd line contains N space-separated integers denoting elements of the array.

Output Format
Print a single integer denoting the smallest positive integer not present in nums.

Example 1
Input
3
1 2 0
Output
3
Explanation
The numbers in the range [1, 2] are all in the array.

Example 2
Input
4
3 4 -1 1
Output
2
Explanation
1 is in the array but 2 is missing.

Example 3
Input
5
7 8 9 11 12
Output
1
Explanation
The smallest positive integer 1 is missing.

Constraints
1 <= N <= 10^5
-2^31 <= nums[i] <= 2^31 - 1
*/

import java.io.*;
import java.util.*;

public class firstMissingPositive {
    static class Solution {
        public int firstMissingPositive(int[] nums, int n) {
            // Cyclic sort: place each value v in [1, n] at index v - 1
            for (int i = 0; i < n; i++) {
                while (nums[i] >= 1 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                    int targetIdx = nums[i] - 1;
                    int temp = nums[targetIdx];
                    nums[targetIdx] = nums[i];
                    nums[i] = temp;
                }
            }

            // First index where nums[i] != i + 1 gives the smallest missing positive
            for (int i = 0; i < n; i++) {
                if (nums[i] != i + 1) {
                    return i + 1;
                }
            }

            return n + 1;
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
            System.out.println(obj.firstMissingPositive(nums, n));
        }
        sc.close();
    }
}
