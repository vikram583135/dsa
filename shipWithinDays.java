/*
Capacity To Ship Packages Within D Days

A conveyor belt has packages that must be shipped from one port to another within D days.
The i-th package on the conveyor belt has a weight of weights[i]. Each day, we load the ship
with packages on the conveyor belt (in the order given by weights). We may not load more weight
than the maximum weight capacity of the ship.

Return the least weight capacity of the ship that will result in all the packages on the conveyor
belt being shipped within D days.

Input Format
1st line contains an integer N denoting the number of packages.
2nd line contains N space-separated integers denoting weights[i].
3rd line contains an integer D denoting the number of days.

Output Format
Print a single integer denoting the minimum ship capacity.

Example 1
Input
10
1 2 3 4 5 6 7 8 9 10
5
Output
15
Explanation
A ship capacity of 15 is the minimum to ship all the packages in 5 days:
1st day: 1, 2, 3, 4, 5
2nd day: 6, 7
3rd day: 8
4th day: 9
5th day: 10

Example 2
Input
6
3 2 2 4 1 4
3
Output
6

Example 3
Input
5
1 2 3 1 1
4
Output
3

Constraints
1 <= D <= N <= 5 * 10^4
1 <= weights[i] <= 500
*/

import java.io.*;
import java.util.*;

public class shipWithinDays {
    static class Solution {
        public int shipWithinDays(int[] weights, int days) {
            int low = 0;
            int high = 0;
            for (int w : weights) {
                low = Math.max(low, w); // Minimum capacity must hold the heaviest package
                high += w;              // Maximum capacity ships all packages in 1 day
            }

            int ans = high;
            while (low <= high) {
                int mid = low + (high - low) / 2;

                if (canShip(weights, days, mid)) {
                    ans = mid;
                    high = mid - 1; // Try smaller capacity
                } else {
                    low = mid + 1;  // Need larger capacity
                }
            }

            return ans;
        }

        private boolean canShip(int[] weights, int days, int capacity) {
            int daysNeeded = 1;
            int currentLoad = 0;

            for (int w : weights) {
                if (currentLoad + w > capacity) {
                    daysNeeded++;
                    currentLoad = w;
                    if (daysNeeded > days) return false;
                } else {
                    currentLoad += w;
                }
            }

            return daysNeeded <= days;
        }
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            int[] weights = new int[n];
            for (int i = 0; i < n; i++) {
                weights[i] = sc.nextInt();
            }
            int days = sc.nextInt();

            Solution obj = new Solution();
            System.out.println(obj.shipWithinDays(weights, days));
        }
        sc.close();
    }
}
