/*
Single Element in a Sorted Array

You are given a sorted array consisting of only integers where every element appears exactly twice,
except for one element which appears exactly once.

Return the single element that appears only once.
Your solution must run in O(log N) time and O(1) space.

Input Format
1st line contains an integer N denoting the size of the array (N is always odd).
2nd line contains N space-separated integers denoting elements of the sorted array.

Output Format
Print a single integer denoting the unique element.

Example 1
Input
9
1 1 2 3 3 4 4 8 8
Output
2

Example 2
Input
7
3 3 7 7 10 11 11
Output
10

Example 3
Input
1
5
Output
5

Constraints
1 <= N <= 10^5
0 <= nums[i] <= 10^5
*/

import java.io.*;
import java.util.*;

public class singleNonDuplicate {
    static class Solution {
        public int singleNonDuplicate(int[] nums, int n) {
            int low = 0;
            int high = n - 1;

            while (low < high) {
                int mid = low + (high - low) / 2;

                // Force mid to be even so we can inspect the pair (mid, mid + 1)
                if (mid % 2 == 1) {
                    mid--;
                }

                // Before the single element, pairs align at (even, odd) indices
                if (nums[mid] == nums[mid + 1]) {
                    low = mid + 2;
                } else {
                    high = mid;
                }
            }

            return nums[low];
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
            System.out.println(obj.singleNonDuplicate(nums, n));
        }
        sc.close();
    }
}
