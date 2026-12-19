/*
Meeting Rooms II

Given an array of meeting time intervals where intervals[i] = [start_i, end_i],
return the minimum number of conference rooms required so that no two overlapping
meetings share the same room.

Note: A meeting ending at time T and another starting at time T do not overlap
(the same room can be reused).

Input Format
1st line contains an integer N denoting the number of meetings.
Next N lines contain two space-separated integers denoting start_i and end_i.

Output Format
Print a single integer denoting the minimum number of conference rooms required.

Example 1
Input
3
0 30
5 10
15 20
Output
2
Explanation
Meeting [0, 30] occupies room 1. Meeting [5, 10] needs room 2.
Meeting [15, 20] reuses room 2 after [5, 10] ends.

Example 2
Input
2
7 10
2 4
Output
1
Explanation
The meetings do not overlap, so 1 room suffices.

Example 3
Input
3
0 10
10 20
20 30
Output
1
Explanation
Back-to-back meetings can reuse the same room.

Constraints
0 <= N <= 10^5
0 <= start_i < end_i <= 10^6
*/

import java.io.*;
import java.util.*;

public class minMeetingRooms {
    static class Solution {
        public int minMeetingRooms(int[][] intervals, int n) {
            if (n <= 1) return n;

            int[] starts = new int[n];
            int[] ends = new int[n];

            for (int i = 0; i < n; i++) {
                starts[i] = intervals[i][0];
                ends[i] = intervals[i][1];
            }

            // Sort start and end times independently for chronological sweep
            Arrays.sort(starts);
            Arrays.sort(ends);

            int usedRooms = 0;
            int maxRooms = 0;
            int s = 0;
            int e = 0;

            while (s < n) {
                if (starts[s] < ends[e]) {
                    // A new meeting starts before the earliest ongoing one ends
                    usedRooms++;
                    maxRooms = Math.max(maxRooms, usedRooms);
                    s++;
                } else {
                    // A meeting ended (starts[s] >= ends[e]); free up a room
                    usedRooms--;
                    e++;
                }
            }

            return maxRooms;
        }
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            int[][] intervals = new int[n][2];
            for (int i = 0; i < n; i++) {
                intervals[i][0] = sc.nextInt();
                intervals[i][1] = sc.nextInt();
            }

            Solution obj = new Solution();
            System.out.println(obj.minMeetingRooms(intervals, n));
        }
        sc.close();
    }
}
