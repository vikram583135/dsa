/*
Find the Duplicate Number

Given an integer array nums containing N integers where each integer is in the range [1, N - 1] inclusive,
there is only one repeated number in nums (which may appear two or more times).
Return this repeated number without modifying the array and using only O(1) auxiliary space.

Input Format
1st line contains an integer N denoting the size of the array.
2nd line contains N space-separated integers denoting elements of the array.

Output Format
Print the single duplicate integer.

Example 1
Input
5
1 3 4 2 2
Output
2

Example 2
Input
5
3 1 3 4 2
Output
3

Example 3
Input
5
2 2 2 2 2
Output
2

Constraints
2 <= N <= 10^5 + 1
1 <= nums[i] <= N - 1
Exactly one integer appears more than once (it may repeat more than twice).
*/

import java.io.*;
import java.util.*;

public class findDuplicate {
    static class Solution {
        public int findDuplicateNumber(int[] nums) {
            // Treat array values as next-index pointers (guaranteed cycle from duplicate value)
            int slow = nums[0];
            int fast = nums[0];

            // Phase 1: Find intersection point inside the cycle
            do {
                slow = nums[slow];
                fast = nums[nums[fast]];
            } while (slow != fast);

            // Phase 2: Reset slow to head; meeting point is the cycle entrance (duplicate)
            slow = nums[0];
            while (slow != fast) {
                slow = nums[slow];
                fast = nums[fast];
            }

            return slow;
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
            System.out.println(obj.findDuplicateNumber(nums));
        }
        sc.close();
    }
}
