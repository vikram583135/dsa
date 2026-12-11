/*
Edit Distance

Given two strings word1 and word2, return the minimum number of operations required
to convert word1 to word2.

You have the following three operations permitted on a word:
1. Insert a character
2. Delete a character
3. Replace a character

Input Format
1st line contains string word1.
2nd line contains string word2.

Output Format
Print a single integer denoting the minimum number of operations required.

Example 1
Input
horse
ros
Output
3
Explanation
horse -> rorse (replace 'h' with 'r')
rorse -> rose (remove 'r')
rose -> ros (remove 'e')

Example 2
Input
intention
execution
Output
5
Explanation
intention -> inention (remove 't')
inention -> enention (replace 'i' with 'e')
enention -> exention (replace 'n' with 'x')
exention -> exection (replace 'n' with 'c')
exection -> execution (insert 'u')

Constraints
0 <= word1.length, word2.length <= 500
word1 and word2 consist of lowercase English letters.
*/

import java.io.*;
import java.util.*;

public class editDistance {
    static class Solution {
        public int minDistance(String word1, String word2) {
            // Ensure word2 is the shorter string to minimize space complexity
            if (word1.length() < word2.length()) {
                return minDistance(word2, word1);
            }

            int m = word1.length();
            int n = word2.length();
            int[] dp = new int[n + 1];

            for (int j = 0; j <= n; j++) {
                dp[j] = j;
            }

            for (int i = 1; i <= m; i++) {
                int prevDiag = dp[0]; // Represents dp[i - 1][j - 1]
                dp[0] = i;            // Cost of deleting i characters to match empty prefix
                char c1 = word1.charAt(i - 1);

                for (int j = 1; j <= n; j++) {
                    int temp = dp[j]; // Save dp[i - 1][j] before overwriting
                    if (c1 == word2.charAt(j - 1)) {
                        dp[j] = prevDiag;
                    } else {
                        // 1 + min(replace, delete, insert)
                        dp[j] = 1 + Math.min(prevDiag, Math.min(dp[j], dp[j - 1]));
                    }
                    prevDiag = temp;
                }
            }

            return dp[n];
        }
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        String word1 = sc.hasNextLine() ? sc.nextLine() : "";
        String word2 = sc.hasNextLine() ? sc.nextLine() : "";

        Solution obj = new Solution();
        System.out.println(obj.minDistance(word1, word2));
        sc.close();
    }
}
