/*
Minimum Number of Arrows to Burst Balloons

There are some spherical balloons taped onto a flat wall that represents the XY-plane.
The balloons are represented as a 2D integer array points where points[i] = [x_start, x_end]
denotes a balloon whose horizontal diameter stretches between x_start and x_end.

Arrows can be shot up directly vertically (in the positive y-direction) from different points
along the x-axis. A balloon with x_start and x_end is burst by an arrow shot at x if
x_start <= x <= x_end. There is no limit to the number of arrows that can be shot.

Return the minimum number of arrows that must be shot to burst all balloons.

Input Format
1st line contains an integer N denoting the number of balloons.
Next N lines contain two space-separated integers denoting x_start and x_end.

Output Format
Print a single integer denoting the minimum number of arrows required.

Example 1
Input
4
10 16
2 8
1 6
7 12
Output
2
Explanation
Shoot an arrow at x = 6 (bursting [2, 8] and [1, 6]), and another at x = 11 (bursting [10, 16] and [7, 12]).

Example 2
Input
4
1 2
3 4
5 6
7 8
Output
4

Example 3
Input
4
1 2
2 3
3 4
4 5
Output
2
Explanation
Touching endpoints share an arrow: x = 2 bursts [1, 2] and [2, 3]; x = 4 bursts [3, 4] and [4, 5].

Constraints
0 <= N <= 10^5
-2^31 <= x_start < x_end <= 2^31 - 1
*/

import java.io.*;
import java.util.*;

public class findMinArrowShots {
    static class Solution {
        public int findMinArrowShots(int[][] points, int n) {
            if (n == 0) return 0;

            // Sort by end coordinate using Integer.compare to avoid overflow
            Arrays.sort(points, (a, b) -> Integer.compare(a[1], b[1]));

            int arrows = 1;
            int arrowPos = points[0][1];

            for (int i = 1; i < n; i++) {
                // Touching intervals (start == arrowPos) are burst by the same arrow
                if (points[i][0] > arrowPos) {
                    arrows++;
                    arrowPos = points[i][1];
                }
            }

            return arrows;
        }
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            int[][] points = new int[n][2];
            for (int i = 0; i < n; i++) {
                points[i][0] = sc.nextInt();
                points[i][1] = sc.nextInt();
            }

            Solution obj = new Solution();
            System.out.println(obj.findMinArrowShots(points, n));
        }
        sc.close();
    }
}
