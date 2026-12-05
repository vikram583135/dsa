/*
Decode Ways

A message containing letters from A-Z can be encoded into numbers using the following mapping:
'A' -> "1"
'B' -> "2"
...
'Z' -> "26"

To decode an encoded message, all the digits must be grouped then mapped back into letters
using the reverse of the mapping above (there may be multiple ways).

Given a string s containing only digits, return the number of ways to decode it.

Input Format
A single line containing the digit string s.

Output Format
Print a single integer denoting the number of ways to decode the string.

Example 1
Input
12
Output
2
Explanation
"12" could be decoded as "AB" (1 2) or "L" (12).

Example 2
Input
226
Output
3
Explanation
"226" could be decoded as "BZ" (2 26), "VF" (22 6), or "BBF" (2 2 6).

Example 3
Input
06
Output
0
Explanation
"06" cannot be mapped to "F" because of the leading zero ("6" is different from "06").

Constraints
1 <= s.length <= 100
s contains only digits and may contain leading zero(s).
*/

import java.io.*;
import java.util.*;

public class numDecodings {
    static class Solution {
        public int numDecodings(String s) {
            if (s == null || s.length() == 0 || s.charAt(0) == '0') {
                return 0;
            }

            int prev2 = 1; // Ways to decode empty prefix
            int prev1 = 1; // Ways to decode first character (guaranteed != '0')

            for (int i = 1; i < s.length(); i++) {
                int curr = 0;

                // Single-digit decode (1..9)
                if (s.charAt(i) != '0') {
                    curr += prev1;
                }

                // Two-digit decode (10..26)
                int twoDigit = (s.charAt(i - 1) - '0') * 10 + (s.charAt(i) - '0');
                if (twoDigit >= 10 && twoDigit <= 26) {
                    curr += prev2;
                }

                prev2 = prev1;
                prev1 = curr;
            }

            return prev1;
        }
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNext()) {
            String s = sc.next();
            Solution obj = new Solution();
            System.out.println(obj.numDecodings(s));
        }
        sc.close();
    }
}
