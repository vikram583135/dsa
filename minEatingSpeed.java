/*
Koko Eating Bananas

Koko loves to eat bananas. There are N piles of bananas, the i-th pile has piles[i] bananas.
The guards have gone and will come back in H hours.

Koko can decide her bananas-per-hour eating speed of K. Each hour, she chooses some pile of bananas
and eats K bananas from that pile. If the pile has less than K bananas, she eats all of them instead
and will not eat any more bananas during this hour.

Koko likes to eat slowly but still wants to finish eating all the bananas before the guards return.
Return the minimum integer K such that she can eat all the bananas within H hours.

Input Format
1st line contains an integer N denoting the number of piles.
2nd line contains N space-separated integers denoting the number of bananas in each pile.
3rd line contains an integer H denoting the available hours.

Output Format
Print a single integer denoting the minimum eating speed K.

Example 1
Input
4
3 6 7 11
8
Output
4

Example 2
Input
5
30 11 23 4 20
5
Output
30

Example 3
Input
5
30 11 23 4 20
6
Output
23

Constraints
1 <= N <= 10^4
N <= H <= 10^9
1 <= piles[i] <= 10^9
*/

import java.io.*;
import java.util.*;

public class minEatingSpeed {
    static class Solution {
        public int minEatingSpeed(int[] piles, int h) {
            int low = 1;
            int high = 0;
            for (int pile : piles) {
                high = Math.max(high, pile);
            }

            int ans = high;
            while (low <= high) {
                int mid = low + (high - low) / 2;

                if (canFinish(piles, h, mid)) {
                    ans = mid;
                    high = mid - 1; // Try smaller speed
                } else {
                    low = mid + 1;  // Need faster speed
                }
            }

            return ans;
        }

        private boolean canFinish(int[] piles, int h, int speed) {
            long totalHours = 0;
            for (int pile : piles) {
                // Ceiling division: (pile + speed - 1) / speed
                totalHours += (pile + speed - 1L) / speed;
                if (totalHours > h) return false;
            }
            return totalHours <= h;
        }
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            int[] piles = new int[n];
            for (int i = 0; i < n; i++) {
                piles[i] = sc.nextInt();
            }
            int h = sc.nextInt();

            Solution obj = new Solution();
            System.out.println(obj.minEatingSpeed(piles, h));
        }
        sc.close();
    }
}
