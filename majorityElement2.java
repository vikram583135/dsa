/*
Majority Element II

Given an integer array nums of size N, find all elements that appear more than floor(N / 3) times.
You must solve the problem in O(N) time and O(1) auxiliary space.

Input Format
1st line contains an integer N denoting the size of the array.
2nd line contains N space-separated integers denoting elements of the array.

Output Format
Print the majority elements in ascending order separated by spaces, or an empty line if none exist.

Example 1
Input
3
3 2 3
Output
3

Example 2
Input
1
1
Output
1

Example 3
Input
2
1 2
Output
1 2

Example 4
Input
4
1 2 3 4
Output

Explanation
No element appears more than floor(4 / 3) = 1 time.

Constraints
1 <= N <= 5 * 10^4
-10^9 <= nums[i] <= 10^9
*/

import java.io.*;
import java.util.*;

public class majorityElement2 {
    static class Solution {
        public List<Integer> majorityElement(int[] nums, int n) {
            int cand1 = 0, cand2 = 0;
            int count1 = 0, count2 = 0;

            // Phase 1: Extended Boyer-Moore voting (at most 2 elements can exceed n / 3)
            for (int num : nums) {
                if (count1 > 0 && num == cand1) {
                    count1++;
                } else if (count2 > 0 && num == cand2) {
                    count2++;
                } else if (count1 == 0) {
                    cand1 = num;
                    count1 = 1;
                } else if (count2 == 0) {
                    cand2 = num;
                    count2 = 1;
                } else {
                    count1--;
                    count2--;
                }
            }

            // Phase 2: Verify actual frequencies of the surviving candidates
            int verify1 = 0, verify2 = 0;
            for (int num : nums) {
                if (count1 > 0 && num == cand1) {
                    verify1++;
                } else if (count2 > 0 && num == cand2) {
                    verify2++;
                }
            }

            List<Integer> result = new ArrayList<>();
            int threshold = n / 3;
            if (verify1 > threshold) result.add(cand1);
            if (verify2 > threshold) result.add(cand2);
            Collections.sort(result);
            return result;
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
            List<Integer> res = obj.majorityElement(nums, n);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < res.size(); i++) {
                if (i > 0) sb.append(" ");
                sb.append(res.get(i));
            }
            System.out.println(sb.toString());
        }
        sc.close();
    }
}
