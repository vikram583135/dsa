/*
Meeting Rooms

Given an array of meeting time intervals where intervals[i] = [start_i, end_i],
determine if a person could attend all meetings without any overlap.

Note: Back-to-back meetings (e.g., [0, 10] and [10, 20]) do not overlap.

Input Format
1st line contains an integer N denoting the number of meetings.
Next N lines contain two space-separated integers denoting start_i and end_i.

Output Format
Print true if a person can attend all meetings, otherwise false.

Example 1
Input
3
0 30
5 10
15 20
Output
false
Explanation
Meeting [0, 30] overlaps with [5, 10] and [15, 20].

Example 2
Input
2
7 10
2 4
Output
true
Explanation
After sorting: [2, 4], [7, 10]. No meetings overlap.

Example 3
Input
2
0 10
10 20
Output
true
Explanation
The first meeting ends at 10 and the second starts at 10, so there is no overlap.

Constraints
0 <= N <= 10^5
0 <= start_i < end_i <= 10^6
*/

import java.io.*;
import java.util.*;

public class canAttendMeetings {
    static class Solution {
        public boolean canAttendMeetings(int[][] intervals, int n) {
            if (n <= 1) return true;

            // Sort intervals by start time ascending
            Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

            for (int i = 1; i < n; i++) {
                // If current meeting starts before the previous meeting ends, overlap exists
                if (intervals[i][0] < intervals[i - 1][1]) {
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
            int[][] intervals = new int[n][2];
            for (int i = 0; i < n; i++) {
                intervals[i][0] = sc.nextInt();
                intervals[i][1] = sc.nextInt();
            }

            Solution obj = new Solution();
            System.out.println(obj.canAttendMeetings(intervals, n));
        }
        sc.close();
    }
}
