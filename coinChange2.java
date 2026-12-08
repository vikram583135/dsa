/*
Coin Change II

You are given an integer array coins representing coins of different denominations
and an integer amount representing a total amount of money.

Return the number of combinations that make up that amount.
If that amount of money cannot be made up by any combination of the coins, return 0.
You may assume that you have an infinite number of each kind of coin.

Input Format
1st line contains an integer N denoting the number of coin denominations.
2nd line contains N space-separated integers denoting coin denominations.
3rd line contains an integer amount.

Output Format
Print a single integer denoting the number of combinations to make up the amount.

Example 1
Input
3
1 2 5
5
Output
4
Explanation
There are four ways to make up the amount 5:
5 = 5
5 = 2 + 2 + 1
5 = 2 + 1 + 1 + 1
5 = 1 + 1 + 1 + 1 + 1

Example 2
Input
1
2
3
Output
0
Explanation
The amount of 3 cannot be made up just with coins of 2.

Example 3
Input
1
10
10
Output
1

Constraints
1 <= N <= 300
1 <= coins[i] <= 5000
All the values of coins are unique.
0 <= amount <= 5000
*/

import java.io.*;
import java.util.*;

public class coinChange2 {
    static class Solution {
        public int change(int amount, int[] coins) {
            int[] dp = new int[amount + 1];
            dp[0] = 1;

            // Outer loop over coins ensures combinations (not permutations) are counted
            for (int coin : coins) {
                for (int x = coin; x <= amount; x++) {
                    dp[x] += dp[x - coin];
                }
            }

            return dp[amount];
        }
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            int[] coins = new int[n];
            for (int i = 0; i < n; i++) {
                coins[i] = sc.nextInt();
            }
            int amount = sc.nextInt();

            Solution obj = new Solution();
            System.out.println(obj.change(amount, coins));
        }
        sc.close();
    }
}
