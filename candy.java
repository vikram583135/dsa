/*
Candy

There are N children standing in a line. Each child is assigned a rating value given in
the integer array ratings. You are giving candies to these children subjected to the
following requirements:
- Each child must have at least 1 candy.
- Children with a higher rating get more candies than their immediate neighbors.

Return the minimum number of candies you need to have to distribute to the children.

Input Format
1st line contains an integer N denoting the number of children.
2nd line contains N space-separated integers denoting ratings.

Output Format
Print the minimum total number of candies required.

Example 1
Input
3
1 0 2
Output
5

Explanation
Allocate [2, 1, 2] candies.

Example 2
Input
3
1 2 2
Output
4

Explanation
Allocate [1, 2, 1] candies. Equal ratings do not require equal candies.

Example 3
Input
5
1 3 4 5 2
Output
11

Explanation
Allocate [1, 2, 3, 4, 1] candies.

Constraints
1 <= N <= 2 * 10^4
0 <= ratings[i] <= 2 * 10^4
*/

import java.io.*;
import java.util.*;

public class candy {
    static class Solution {
        public long minCandies(int[] ratings) {
            int n = ratings.length;
            if (n == 0) return 0;

            int[] candies = new int[n];
            Arrays.fill(candies, 1);

            // Pass 1 (left -> right): satisfy left-neighbor constraint
            for (int i = 1; i < n; i++) {
                if (ratings[i] > ratings[i - 1]) {
                    candies[i] = candies[i - 1] + 1;
                }
            }

            // Pass 2 (right -> left): satisfy right-neighbor constraint without breaking pass 1
            long total = candies[n - 1];
            for (int i = n - 2; i >= 0; i--) {
                if (ratings[i] > ratings[i + 1]) {
                    candies[i] = Math.max(candies[i], candies[i + 1] + 1);
                }
                total += candies[i];
            }

            return total;
        }
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            int[] ratings = new int[n];
            for (int i = 0; i < n; i++) {
                ratings[i] = sc.nextInt();
            }

            Solution obj = new Solution();
            System.out.println(obj.minCandies(ratings));
        }
        sc.close();
    }
}
