/*
Word Break

Given a string s and a dictionary of strings wordDict, return true if s can be segmented
into a space-separated sequence of one or more dictionary words.

Note that the same word in the dictionary may be reused multiple times in the segmentation.

Input Format
1st line contains the string s.
2nd line contains an integer K denoting the number of words in wordDict.
3rd line contains K space-separated words in wordDict.

Output Format
Print true if s can be segmented, otherwise false.

Example 1
Input
leetcode
2
leet code
Output
true
Explanation
Return true because "leetcode" can be segmented as "leet code".

Example 2
Input
applepenapple
2
apple pen
Output
true
Explanation
Return true because "applepenapple" can be segmented as "apple pen apple".

Example 3
Input
catsandog
5
cats dog sand and cat
Output
false

Constraints
1 <= s.length <= 300
1 <= wordDict.length <= 1000
1 <= wordDict[i].length <= 20
s and wordDict[i] consist of only lowercase English letters.
*/

import java.io.*;
import java.util.*;

public class wordBreak {
    static class Solution {
        public boolean wordBreak(String s, List<String> wordDict) {
            Set<String> dict = new HashSet<>(wordDict);
            int maxLen = 0;
            for (String word : wordDict) {
                maxLen = Math.max(maxLen, word.length());
            }

            int n = s.length();
            // dp[i] is true if s[0..i) can be segmented into dictionary words
            boolean[] dp = new boolean[n + 1];
            dp[0] = true;

            for (int i = 1; i <= n; i++) {
                // Only check suffix lengths up to maxLen for efficiency
                for (int j = i - 1; j >= Math.max(0, i - maxLen); j--) {
                    if (dp[j] && dict.contains(s.substring(j, i))) {
                        dp[i] = true;
                        break;
                    }
                }
            }

            return dp[n];
        }
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNext()) {
            String s = sc.next();
            if (sc.hasNextInt()) {
                int k = sc.nextInt();
                List<String> wordDict = new ArrayList<>(k);
                for (int i = 0; i < k; i++) {
                    wordDict.add(sc.next());
                }

                Solution obj = new Solution();
                System.out.println(obj.wordBreak(s, wordDict));
            }
        }
        sc.close();
    }
}
