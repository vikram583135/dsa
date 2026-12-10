/*
Longest Common Subsequence

Given two strings text1 and text2, return the length of their longest common subsequence.
If there is no common subsequence, return 0.

A subsequence of a string is a new string generated from the original string with some characters
(can be none) deleted without changing the relative order of the remaining characters.
A common subsequence of two strings is a subsequence that is common to both strings.

Input Format
1st line contains string text1.
2nd line contains string text2.

Output Format
Print a single integer denoting the length of the longest common subsequence.

Example 1
Input
abcde
ace
Output
3
Explanation
The longest common subsequence is "ace" and its length is 3.

Example 2
Input
abc
abc
Output
3
Explanation
The longest common subsequence is "abc" and its length is 3.

Example 3
Input
abc
def
Output
0
Explanation
There is no such common subsequence, so the result is 0.

Constraints
1 <= text1.length, text2.length <= 1000
text1 and text2 consist of only lowercase English characters.
*/

import java.io.*;
import java.util.*;

public class longestCommonSubsequence {
    static class Solution {
        public int longestCommonSubsequence(String text1, String text2) {
            // Ensure text2 is the shorter string to minimize space complexity
            if (text1.length() < text2.length()) {
                return longestCommonSubsequence(text2, text1);
            }

            int m = text1.length();
            int n = text2.length();
            int[] dp = new int[n + 1];

            for (int i = 1; i <= m; i++) {
                int prevDiag = 0; // Tracks dp[i - 1][j - 1]
                char c1 = text1.charAt(i - 1);

                for (int j = 1; j <= n; j++) {
                    int temp = dp[j]; // Save dp[i - 1][j] before overwriting
                    if (c1 == text2.charAt(j - 1)) {
                        dp[j] = prevDiag + 1;
                    } else {
                        dp[j] = Math.max(dp[j], dp[j - 1]);
                    }
                    prevDiag = temp;
                }
            }

            return dp[n];
        }
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNext()) {
            String text1 = sc.next();
            if (sc.hasNext()) {
                String text2 = sc.next();
                Solution obj = new Solution();
                System.out.println(obj.longestCommonSubsequence(text1, text2));
            }
        }
        sc.close();
    }
}
