/*
Median of Two Sorted Arrays

Given two sorted integer arrays nums1 and nums2 of sizes M and N respectively,
return the median of the two sorted arrays.
The overall runtime complexity must be O(log(min(M, N))).

Input Format
1st line contains two integers M and N denoting the sizes of the two arrays.
2nd line contains M space-separated sorted integers (nums1), if M > 0.
3rd line contains N space-separated sorted integers (nums2), if N > 0.

Output Format
Print the median as a floating-point number.

Example 1
Input
2 1
1 3
2
Output
2.0

Example 2
Input
2 2
1 2
3 4
Output
2.5

Example 3
Input
0 2
1 2
Output
1.5

Constraints
0 <= M <= 10^5
0 <= N <= 10^5
1 <= M + N <= 2 * 10^5
-10^9 <= nums1[i], nums2[i] <= 10^9
*/

import java.io.*;
import java.util.*;

public class medianTwoSortedArrays {
    static class Solution {
        public double findMedianSortedArrays(int[] nums1, int[] nums2) {
            // Binary search on the smaller array to keep O(log(min(M, N))) time
            if (nums1.length > nums2.length) {
                return findMedianSortedArrays(nums2, nums1);
            }

            int m = nums1.length;
            int n = nums2.length;
            int half = (m + n + 1) / 2;

            int low = 0, high = m;
            while (low <= high) {
                int cut1 = low + (high - low) / 2;
                int cut2 = half - cut1;

                int left1 = (cut1 == 0) ? Integer.MIN_VALUE : nums1[cut1 - 1];
                int right1 = (cut1 == m) ? Integer.MAX_VALUE : nums1[cut1];
                int left2 = (cut2 == 0) ? Integer.MIN_VALUE : nums2[cut2 - 1];
                int right2 = (cut2 == n) ? Integer.MAX_VALUE : nums2[cut2];

                if (left1 <= right2 && left2 <= right1) {
                    if ((m + n) % 2 == 1) {
                        return Math.max(left1, left2);
                    }
                    // Cast to long before addition to prevent integer overflow
                    return ((long) Math.max(left1, left2) + Math.min(right1, right2)) / 2.0;
                } else if (left1 > right2) {
                    high = cut1 - 1;
                } else {
                    low = cut1 + 1;
                }
            }

            return 0.0;
        }
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int m = sc.nextInt();
            int n = sc.nextInt();
            int[] nums1 = new int[m];
            for (int i = 0; i < m; i++) {
                nums1[i] = sc.nextInt();
            }
            int[] nums2 = new int[n];
            for (int i = 0; i < n; i++) {
                nums2[i] = sc.nextInt();
            }

            Solution obj = new Solution();
            System.out.println(obj.findMedianSortedArrays(nums1, nums2));
        }
        sc.close();
    }
}
