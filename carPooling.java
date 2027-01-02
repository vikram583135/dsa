/*
Car Pooling

There is a car with capacity empty seats. The vehicle only drives east (cannot turn around).
You are given the integer capacity and N trips, where trips[i] = [numPassengers, from, to]
indicates that the i-th trip has numPassengers passengers and the locations to pick them up
and drop them off are from and to respectively (measured in km east of the start).

Return true if it is possible to pick up and drop off all passengers for all the given trips,
or false otherwise.

Input Format
1st line contains two integers N and capacity.
Next N lines each contain three space-separated integers: numPassengers from to.

Output Format
Print "true" if all trips fit within capacity, otherwise "false".

Example 1
Input
2 4
2 1 5
3 3 7
Output
false

Explanation
Between km 3 and km 5, 2 + 3 = 5 passengers are onboard, exceeding capacity 4.

Example 2
Input
2 5
2 1 5
3 3 7
Output
true

Example 3
Input
2 3
2 1 5
3 5 7
Output
true

Explanation
At km 5, the 2 passengers drop off before the 3 new passengers board.

Constraints
1 <= N <= 1000
1 <= capacity <= 10^5
1 <= numPassengers <= 100
0 <= from < to <= 1000
*/

import java.io.*;
import java.util.*;

public class carPooling {
    static class Solution {
        public boolean canPool(int[][] trips, int capacity) {
            int maxStop = 0;
            for (int[] trip : trips) {
                if (trip[2] > maxStop) {
                    maxStop = trip[2];
                }
            }

            // Difference array records net passenger change at each stop
            int[] diff = new int[maxStop + 1];
            for (int[] trip : trips) {
                int passengers = trip[0];
                int from = trip[1];
                int to = trip[2];
                diff[from] += passengers;
                diff[to] -= passengers; // Drop-offs free seats before check at the same stop
            }

            long current = 0;
            for (int delta : diff) {
                current += delta;
                if (current > capacity) {
                    return false;
                }
            }

            return true;
        }
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            int capacity = sc.nextInt();
            int[][] trips = new int[n][3];
            for (int i = 0; i < n; i++) {
                trips[i][0] = sc.nextInt();
                trips[i][1] = sc.nextInt();
                trips[i][2] = sc.nextInt();
            }

            Solution obj = new Solution();
            System.out.println(obj.canPool(trips, capacity));
        }
        sc.close();
    }
}
