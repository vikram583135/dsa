/*
Contains Duplicate

Given an integer array nums of size N, return true if any value appears at least twice
in the array, and return false if every element is distinct.

Input Format
1st line contains an integer N denoting the size of the array.
2nd line contains N space-separated integers denoting elements of the array.

Output Format
Print true if any value appears at least twice, otherwise false.

Example 1
Input
4
1 2 3 1
Output
true

Example 2
Input
4
1 2 3 4
Output
false

Example 3
Input
10
1 1 1 3 3 4 3 2 4 2
Output
true

Constraints
1 <= N <= 10^5
-10^9 <= nums[i] <= 10^9
*/

import java.io.*;
import java.util.*;

public class containsDuplicate {
    static class Solution {
        public boolean containsDuplicate(int[] nums, int n) {
            Set<Integer> seen = new HashSet<>(n);

            for (int i = 0; i < n; i++) {
                // HashSet.add() returns false if the element already exists
                if (!seen.add(nums[i])) {
                    return true;
                }
            }

            return false;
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
            System.out.println(obj.containsDuplicate(nums, n));
        }
        sc.close();
    }
}
