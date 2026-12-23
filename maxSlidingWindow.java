/*
Sliding Window Maximum

You are given an array of integers nums of size N, and there is a sliding window of size K
which is moving from the very left of the array to the very right. You can only see the K
numbers in the window. Each time the sliding window moves right by one position.

Return the max value in each sliding window.

Input Format
1st line contains an integer N denoting the size of the array.
2nd line contains N space-separated integers denoting elements of the array.
3rd line contains an integer K denoting the window size.

Output Format
Print (N - K + 1) space-separated integers denoting the maximum of each window.

Example 1
Input
8
1 3 -1 -3 5 3 6 7
3
Output
3 3 5 5 6 7
Explanation
Window position                Max
---------------               -----
[1  3  -1] -3  5  3  6  7       3
 1 [3  -1  -3] 5  3  6  7       3
 1  3 [-1  -3  5] 3  6  7       5
 1  3  -1 [-3  5  3] 6  7       5
 1  3  -1  -3 [5  3  6] 7       6
 1  3  -1  -3  5 [3  6  7]      7

Example 2
Input
1
1
1
Output
1

Constraints
1 <= N <= 10^5
-10^4 <= nums[i] <= 10^4
1 <= K <= N
*/

import java.io.*;
import java.util.*;

public class maxSlidingWindow {
    static class Solution {
        public int[] maxSlidingWindow(int[] nums, int n, int k) {
            if (n == 0 || k == 0) return new int[0];

            int[] result = new int[n - k + 1];
            // Monotonic decreasing deque storing indices
            Deque<Integer> deque = new ArrayDeque<>();

            for (int i = 0; i < n; i++) {
                // Remove indices that have fallen out of the current window
                while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                    deque.pollFirst();
                }

                // Maintain decreasing order: pop smaller or equal elements from the back
                while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]) {
                    deque.pollLast();
                }

                deque.offerLast(i);

                // Record window maximum once the first full window is formed
                if (i >= k - 1) {
                    result[i - k + 1] = nums[deque.peekFirst()];
                }
            }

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
            int k = sc.nextInt();

            Solution obj = new Solution();
            int[] res = obj.maxSlidingWindow(nums, n, k);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < res.length; i++) {
                if (i > 0) sb.append(" ");
                sb.append(res[i]);
            }
            System.out.println(sb.toString());
        }
        sc.close();
    }
}
