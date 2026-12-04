/*
Two Sum II - Input Array Is Sorted

Given a 1-indexed array of integers numbers of size N that is already sorted in non-decreasing order,
find two numbers such that they add up to a specific target number.

Return the 1-based indices of the two numbers, index1 and index2, added by one as an integer array [index1, index2].
The tests are generated such that there is exactly one solution. You may not use the same element twice.
Your solution must use only constant extra space.

Input Format
1st line contains an integer N denoting the size of the array.
2nd line contains N space-separated integers denoting elements of the sorted array.
3rd line contains an integer target.

Output Format
Print two space-separated 1-based integers denoting index1 and index2.

Example 1
Input
4
2 7 11 15
9
Output
1 2
Explanation
The sum of 2 and 7 is 9. Therefore, index1 = 1, index2 = 2.

Example 2
Input
3
2 3 4
6
Output
1 3
Explanation
The sum of 2 and 4 is 6. Therefore, index1 = 1, index2 = 3.

Example 3
Input
2
-1 0
-1
Output
1 2

Constraints
2 <= N <= 3 * 10^4
-1000 <= numbers[i] <= 1000
numbers is sorted in non-decreasing order.
-1000 <= target <= 1000
*/

import java.io.*;
import java.util.*;

public class twoSumSorted {
    static class Solution {
        public int[] twoSum(int[] numbers, int n, int target) {
            int left = 0;
            int right = n - 1;

            while (left < right) {
                int sum = numbers[left] + numbers[right];

                if (sum == target) {
                    return new int[]{left + 1, right + 1};
                } else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }

            return new int[]{-1, -1};
        }
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            int[] numbers = new int[n];
            for (int i = 0; i < n; i++) {
                numbers[i] = sc.nextInt();
            }

            int target = sc.nextInt();

            Solution obj = new Solution();
            int[] res = obj.twoSum(numbers, n, target);
            System.out.println(res[0] + " " + res[1]);
        }
        sc.close();
    }
}
