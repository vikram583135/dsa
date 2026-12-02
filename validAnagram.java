/*
Valid Anagram

Given two strings s and t, return true if t is an anagram of s, and false otherwise.
An Anagram is a word or phrase formed by rearranging the letters of a different word or phrase,
typically using all the original letters exactly once.

Input Format
1st line contains string s.
2nd line contains string t.

Output Format
Print true if t is an anagram of s, otherwise false.

Example 1
Input
anagram
nagaram
Output
true

Example 2
Input
rat
car
Output
false

Constraints
1 <= s.length, t.length <= 5 * 10^4
s and t consist of lowercase English letters.
*/

import java.io.*;
import java.util.*;

public class validAnagram {
    static class Solution {
        public boolean isAnagram(String s, String t) {
            if (s.length() != t.length()) {
                return false;
            }

            int[] freq = new int[26];
            for (int i = 0; i < s.length(); i++) {
                freq[s.charAt(i) - 'a']++;
                freq[t.charAt(i) - 'a']--;
            }

            for (int count : freq) {
                if (count != 0) {
                    return false;
                }
            }

            return true;
        }
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNext()) {
            String s = sc.next();
            if (sc.hasNext()) {
                String t = sc.next();
                Solution obj = new Solution();
                System.out.println(obj.isAnagram(s, t));
            }
        }
        sc.close();
    }
}
