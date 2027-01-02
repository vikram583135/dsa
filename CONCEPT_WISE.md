# 🗂️ Concept-Wise Problem Index

A clean, concept-based organization of all problem files in this repository.
Each entry links to its standalone Java solution.

---

## 📊 Overview

| Concept | # Problems | Files |
| :--- | :---: | :--- |
| Array Basics & Linear Scans | 11 | `arrPr1`, `secLar`, `lestTwice`, `arrPr2`, `arrPr3`, `arrOp`, `lastOcc`, `lenSer1`, `rot`, `arrAdd`, `arrSub` |
| Two Pointers & Pair/Triplet Scanning | 13 | `findDuplicate`, `twoSumSorted`, `moveZeroes`, `validPalindrome`, `longestPalindrome`, `sort012`, `containerWithMostWater`, `threeSum`, `fourSum`, `trappingRainWater`, `diffPairs`, `diviSUmPairMain`, `triplet` |
| Binary Search | 12 | `medianTwoSortedArrays`, `singleNonDuplicate`, `splitArrayLargestSum`, `shipWithinDays`, `minEatingSpeed`, `sqrtX`, `searchInsert`, `searchRange`, `searchRotatedSortedArray`, `search2DMatrix`, `findPeakElement`, `findMinRotated` |
| Sliding Window | 7 | `maxSlidingWindow`, `longestOnes`, `minWindow`, `longestSubstringWithoutRepeating`, `minSubArrayLen`, `characterReplacement`, `checkInclusion` |
| Prefix Sums, Hashing & Running Aggregates | 12 | `subarraySumDivByK`, `firstMissingPositive`, `findMaxLength`, `validAnagram`, `containsDuplicate`, `topKFrequent`, `twoSum`, `groupAnagrams`, `subArraySumK`, `longestConsecutive`, `productExceptSelf`, `sumArrExpSelf` |
| 2D Matrix & Grids | 9 | `search2DMatrix2`, `rottingOranges`, `numIslands`, `maxAreaOfIsland`, `minPathSum`, `setMatrixZeroes`, `rotateMatrix`, `spiralMatrix`, `uniquePaths` |
| Intervals & Sorting | 7 | `carPooling`, `findMinArrowShots`, `canAttendMeetings`, `minMeetingRooms`, `mergeIntervals`, `insertInterval`, `eraseOverlapIntervals` |
| Greedy & Kadane's-Style | 19 | `candy`, `minCostClimbingStairs`, `climbStairs`, `numDecodings`, `coinChange`, `coinChange2`, `canPartition`, `lengthOfLIS`, `longestCommonSubsequence`, `editDistance`, `wordBreak`, `gasStation`, `houseRobber`, `houseRobber2`, `jumpGame`, `jumpGame2`, `maxProductSubArray`, `maxSubArray`, `maxProfit` |
| Voting, Permutation & Combinatorial Tricks | 3 | `majorityElement`, `majorityElement2`, `nextPermutation` |
| Math & Number Theory | 3 | `isprime`, `armStrNum`, `ncr` |
| Pattern Printing & Geometry | 6 | `dimPat`, `contCharPat`, `charPat`, `priNum`, `rigAnFib`, `arrBuilding` |

**Total:** 103 problems · 🟢 Easy 35 · 🟡 Medium 61 · 🔴 Hard 7

---

## 1. 🧱 Array Basics & Linear Scans

> Single-pass traversal, max/min tracking, indexing, counting, and digit-level array arithmetic.

| File | Difficulty | Complexity | Essence |
| :--- | :---: | :--- | :--- |
| [`arrPr1.java`](./arrPr1.java) | 🟢 Easy | O(N) time \| O(1) space | Index of largest element (0-based, smallest tie index) |
| [`secLar.java`](./secLar.java) | 🟢 Easy | O(N) time \| O(1) space | Second largest element in a single pass |
| [`lestTwice.java`](./lestTwice.java) | 🟢 Easy | O(N) time \| O(1) space | Dominant index (element ≥ 2× every other) |
| [`arrPr2.java`](./arrPr2.java) | 🟢 Easy | O(N) time \| O(1) space | Count elements greater than threshold (35) |
| [`arrPr3.java`](./arrPr3.java) | 🟢 Easy | O(N) time \| O(1) space | Compare sum of two arrays |
| [`arrOp.java`](./arrOp.java) | 🟢 Easy | O(N) time \| O(1) space | Sum, floor average, and traversal basics |
| [`lastOcc.java`](./lastOcc.java) | 🟢 Easy | O(N) time \| O(1) space | Last occurrence index of target |
| [`lenSer1.java`](./lenSer1.java) | 🟢 Easy | O(N) time \| O(1) space | All indices of target (1-based collector) |
| [`rot.java`](./rot.java) | 🟢 Easy | O(N) time \| O(1) space | Rotate array by K (triple reversal trick) |
| [`arrAdd.java`](./arrAdd.java) | 🟢 Easy | O(max(N₁, N₂)) | Large-number addition with digit carry |
| [`arrSub.java`](./arrSub.java) | 🟡 Medium | O(max(N₁, N₂)) | Large-number subtraction with digit borrow |

---

## 2. 🎯 Two Pointers & Pair/Triplet Scanning

> Advance two or more indices toward each other or in lockstep to avoid quadratic brute force.

| File | Difficulty | Complexity | Essence |
| :--- | :---: | :--- | :--- |
| [`findDuplicate.java`](./findDuplicate.java) | 🟡 Medium | O(N) time \| O(1) space | Floyd's cycle detection (tortoise & hare) on index graph |
| [`twoSumSorted.java`](./twoSumSorted.java) | 🟡 Medium | O(N) time \| O(1) space | Opposite-end two pointers on sorted array (1-based indices) |
| [`moveZeroes.java`](./moveZeroes.java) | 🟢 Easy | O(N) time \| O(1) space | Read-write two pointers; swap non-zeros forward in-place |
| [`validPalindrome.java`](./validPalindrome.java) | 🟢 Easy | O(N) time \| O(1) space | Inward two pointers; skip non-alphanumeric |
| [`longestPalindrome.java`](./longestPalindrome.java) | 🟡 Medium | O(N²) time \| O(1) space | Expand around center (odd & even palindrome checks) |
| [`sort012.java`](./sort012.java) | 🟡 Medium | O(N) time \| O(1) space | Dutch National Flag — low/mid/high pointers |
| [`containerWithMostWater.java`](./containerWithMostWater.java) | 🟡 Medium | O(N) time \| O(1) space | Shrink from both ends; move the shorter line |
| [`threeSum.java`](./threeSum.java) | 🟡 Medium | O(N²) time \| O(1) space | Sort + fix one element + two-pointer scan |
| [`fourSum.java`](./fourSum.java) | 🟡 Medium | O(N³) time \| O(1) space | Sort + two nested loops + two pointers (use `long`) |
| [`trappingRainWater.java`](./trappingRainWater.java) | 🔴 Hard | O(N) time \| O(1) space | leftMax/rightMax boundary pointers |
| [`diffPairs.java`](./diffPairs.java) | 🟢 Easy | O(N log N) time \| O(1) space | Pairs with difference K |
| [`diviSUmPairMain.java`](./diviSUmPairMain.java) | 🟢 Easy | O(N²) / O(N) time \| O(1) space | Pair sum divisible by K |
| [`triplet.java`](./triplet.java) | 🟡 Medium | O(N³) / O(N²) time \| O(1) space | Geometric progression triplets (b² = a·c) |

---

## 3. 🔍 Binary Search

> Halve the search domain each iteration on sorted arrays, partitioned spaces, or monotonic answer ranges.

| File | Difficulty | Complexity | Essence |
| :--- | :---: | :--- | :--- |
| [`medianTwoSortedArrays.java`](./medianTwoSortedArrays.java) | 🔴 Hard | O(log min(M,N)) time \| O(1) space | Binary search partition across the smaller sorted array |
| [`singleNonDuplicate.java`](./singleNonDuplicate.java) | 🟡 Medium | O(log N) time \| O(1) space | Even-index parity binary search (`nums[mid] == nums[mid+1]`) |
| [`splitArrayLargestSum.java`](./splitArrayLargestSum.java) | 🔴 Hard | O(N log S) time \| O(1) space | Binary search on max subarray sum `[max(a), sum(a)]` |
| [`shipWithinDays.java`](./shipWithinDays.java) | 🟡 Medium | O(N log S) time \| O(1) space | Binary search on capacity `[max(w), sum(w)]` with greedy load check |
| [`minEatingSpeed.java`](./minEatingSpeed.java) | 🟡 Medium | O(N log M) time \| O(1) space | Binary search on monotonic speed `[1, max(piles)]` |
| [`sqrtX.java`](./sqrtX.java) | 🟢 Easy | O(log N) time \| O(1) space | Binary search for the largest integer whose square does not exceed N |
| [`searchInsert.java`](./searchInsert.java) | 🟢 Easy | O(log N) time \| O(1) space | Lower bound binary search for the first value at least the target |
| [`findMinRotated.java`](./findMinRotated.java) | 🟡 Medium | O(log N) time \| O(1) space | Compare `nums[mid]` vs `nums[high]`; narrow to inflection |
| [`searchRange.java`](./searchRange.java) | 🟡 Medium | O(log N) time \| O(1) space | Dual boundary binary search (find first + find last) |
| [`searchRotatedSortedArray.java`](./searchRotatedSortedArray.java) | 🟡 Medium | O(log N) time \| O(1) space | One half is always sorted — discard the other |
| [`search2DMatrix.java`](./search2DMatrix.java) | 🟡 Medium | O(log(M×N)) time \| O(1) space | Map `mid` → `row = mid / N`, `col = mid % N` |
| [`findPeakElement.java`](./findPeakElement.java) | 🟡 Medium | O(log N) time \| O(1) space | Compare `nums[mid]` vs `nums[mid+1]` |

---

## 4. 🪟 Sliding Window

> Expand and contract dynamic windows to track contiguous substring/subarray properties in single passes.

| File | Difficulty | Complexity | Essence |
| :--- | :---: | :--- | :--- |
| [`maxSlidingWindow.java`](./maxSlidingWindow.java) | 🔴 Hard | O(N) time \| O(K) space | Monotonic decreasing deque of indices; front = window max |
| [`longestOnes.java`](./longestOnes.java) | 🟡 Medium | O(N) time \| O(1) space | Sliding window keeping `zeroes ≤ K`; shrink left when exceeded |
| [`minWindow.java`](./minWindow.java) | 🔴 Hard | O(M + N) time \| O(1) space | Expand to cover target freq → contract left to minimize |
| [`checkInclusion.java`](./checkInclusion.java) | 🟡 Medium | O(N₁ + N₂) time \| O(1) space | Fixed window of size \|s1\| + 26-char frequency match count |
| [`characterReplacement.java`](./characterReplacement.java) | 🟡 Medium | O(N) time \| O(1) space | Window with `maxFreq`; shrink when `(len - maxFreq) > k` |
| [`longestSubstringWithoutRepeating.java`](./longestSubstringWithoutRepeating.java) | 🟡 Medium | O(N) time \| O(min(N, Σ)) space | Last-seen map; jump `left = lastSeen[c] + 1` |
| [`minSubArrayLen.java`](./minSubArrayLen.java) | 🟡 Medium | O(N) time \| O(1) space | Shrink window while `currentSum ≥ target` |

---

## 5. ⚡ Prefix Sums, Hashing & Running Aggregates

> Cumulative aggregations enable O(1) range queries and frequency-based subarray identification.

| File | Difficulty | Complexity | Essence |
| :--- | :---: | :--- | :--- |
| [`subarraySumDivByK.java`](./subarraySumDivByK.java) | 🟡 Medium | O(N) time \| O(K) space | Prefix sum modulo frequency array (normalized for negatives) |
| [`firstMissingPositive.java`](./firstMissingPositive.java) | 🔴 Hard | O(N) time \| O(1) space | Cyclic sort: place each `v ∈ [1, N]` at index `v − 1` |
| [`findMaxLength.java`](./findMaxLength.java) | 🟡 Medium | O(N) time \| O(N) space | Prefix balance (`0 → −1`, `1 → +1`) + earliest-index map |
| [`validAnagram.java`](./validAnagram.java) | 🟢 Easy | O(N) time \| O(1) space | 26-char frequency balance array (`+1` for `s`, `-1` for `t`) |
| [`containsDuplicate.java`](./containsDuplicate.java) | 🟢 Easy | O(N) time \| O(N) space | `HashSet.add()` early duplicate detection |
| [`topKFrequent.java`](./topKFrequent.java) | 🟡 Medium | O(N) time \| O(N) space | HashMap frequency counts + bucket sort `buckets[1..N]` |
| [`twoSum.java`](./twoSum.java) | 🟢 Easy | O(N) time \| O(N) space | HashMap complement lookup (`target − nums[i]`) |
| [`groupAnagrams.java`](./groupAnagrams.java) | 🟡 Medium | O(N · K log K) time \| O(N · K) space | Group words by sorted canonical character string |
| [`subArraySumK.java`](./subArraySumK.java) | 🟡 Medium | O(N) time \| O(N) space | Running sum − K exists in prefix map? |
| [`longestConsecutive.java`](./longestConsecutive.java) | 🟡 Medium | O(N) time \| O(N) space | HashSet; only start streaks when `num−1` absent |
| [`productExceptSelf.java`](./productExceptSelf.java) | 🟡 Medium | O(N) time \| O(1) auxiliary space | Prefix pass × suffix pass, no division |
| [`sumArrExpSelf.java`](./sumArrExpSelf.java) | 🟢 Easy | O(N) time \| O(1) space | `result[i] = totalSum − nums[i]` |

---

## 6. 🔄 2D Matrix & Grids

> Transform and traverse 2D arrays with constant-space in-place manipulation.

| File | Difficulty | Complexity | Essence |
| :--- | :---: | :--- | :--- |
| [`search2DMatrix2.java`](./search2DMatrix2.java) | 🟡 Medium | O(M+N) time \| O(1) space | Staircase elimination starting from top-right corner |
| [`rottingOranges.java`](./rottingOranges.java) | 🟡 Medium | O(M×N) time \| O(M×N) space | Multi-source BFS tracking fresh count per minute |
| [`numIslands.java`](./numIslands.java) | 🟡 Medium | O(M×N) time \| O(M×N) stack | In-place DFS flood fill sinking `'1'` → `'0'` |
| [`maxAreaOfIsland.java`](./maxAreaOfIsland.java) | 🟡 Medium | O(M×N) time \| O(M×N) stack | In-place DFS flood fill returning `1 + sum(neighbors)` |
| [`minPathSum.java`](./minPathSum.java) | 🟡 Medium | O(M×N) time \| O(N) space | 1D rolling array DP: `grid[i][j] + min(dp[j], dp[j−1])` |
| [`uniquePaths.java`](./uniquePaths.java) | 🟡 Medium | O(M×N) time \| O(N) space | 1D rolling array DP: `dp[j] += dp[j−1]` |
| [`setMatrixZeroes.java`](./setMatrixZeroes.java) | 🟡 Medium | O(M×N) time \| O(1) space | First row/col as markers + flags |
| [`rotateMatrix.java`](./rotateMatrix.java) | 🟡 Medium | O(N²) time \| O(1) space | Transpose → reverse each row |
| [`spiralMatrix.java`](./spiralMatrix.java) | 🟡 Medium | O(M×N) time \| O(1) space | top/bottom/left/right boundary traversal |

---

## 7. ⏱️ Intervals & Sorting

> Order intervals chronologically to resolve overlap conflicts in linear sweeps.

| File | Difficulty | Complexity | Essence |
| :--- | :---: | :--- | :--- |
| [`carPooling.java`](./carPooling.java) | 🟡 Medium | O(N+M) time \| O(M) space | Difference array sweep checking prefix occupancy vs capacity |
| [`findMinArrowShots.java`](./findMinArrowShots.java) | 🟡 Medium | O(N log N) time \| O(1) space | Sort by end (`Integer.compare`); new arrow when `start > arrowPos` |
| [`canAttendMeetings.java`](./canAttendMeetings.java) | 🟢 Easy | O(N log N) time \| O(1) space | Sort by start time; check adjacent pairs for overlap |
| [`minMeetingRooms.java`](./minMeetingRooms.java) | 🟡 Medium | O(N log N) time \| O(N) space | Sort `starts[]` & `ends[]`; two-pointer sweep for peak overlap |
| [`insertInterval.java`](./insertInterval.java) | 🟡 Medium | O(N) time \| O(N) space | Add left + merge overlapping + add right |
| [`mergeIntervals.java`](./mergeIntervals.java) | 🟡 Medium | O(N log N) time \| O(N) space | Sort by start; merge when `prev.end ≥ curr.start` |
| [`eraseOverlapIntervals.java`](./eraseOverlapIntervals.java) | 🟡 Medium | O(N log N) time \| O(1) space | Sort by end time; greedily drop overlapping intervals |

---

## 8. 💡 Greedy & Kadane's-Style Single-Pass Optimizations

> Local optimal choices lead to global solutions with minimal space overhead.

| File | Difficulty | Complexity | Essence |
| :--- | :---: | :--- | :--- |
| [`candy.java`](./candy.java) | 🔴 Hard | O(N) time \| O(N) space | Two-pass greedy enforcing left then right neighbor constraints |
| [`minCostClimbingStairs.java`](./minCostClimbingStairs.java) | 🟢 Easy | O(N) time \| O(1) space | Minimum cost to reach each step from the preceding two |
| [`climbStairs.java`](./climbStairs.java) | 🟢 Easy | O(N) time \| O(1) space | Fibonacci 1D DP: `curr = prev1 + prev2` |
| [`numDecodings.java`](./numDecodings.java) | 🟡 Medium | O(N) time \| O(1) space | 1D DP: 1-digit (1–9) + 2-digit (10–26) transitions |
| [`maxProfit.java`](./maxProfit.java) | 🟢 Easy | O(N) time \| O(1) space | Track `minPrice`; update `maxProfit = max(maxProfit, price - minPrice)` |
| [`coinChange.java`](./coinChange.java) | 🟡 Medium | O(N · amount) time \| O(amount) space | Bottom-up DP: `dp[i] = min(dp[i], dp[i - coin] + 1)` |
| [`coinChange2.java`](./coinChange2.java) | 🟡 Medium | O(N · amount) time \| O(amount) space | Unbounded Knapsack DP: `dp[x] += dp[x - coin]` |
| [`canPartition.java`](./canPartition.java) | 🟡 Medium | O(N · sum) time \| O(sum) space | 0/1 Knapsack DP: backward scan `dp[s] |= dp[s - num]` |
| [`lengthOfLIS.java`](./lengthOfLIS.java) | 🟡 Medium | O(N log N) time \| O(N) space | Patience sorting: binary search `tails` array |
| [`longestCommonSubsequence.java`](./longestCommonSubsequence.java) | 🟡 Medium | O(M×N) time \| O(min(M,N)) space | Space-optimized 2D DP with `prevDiag` tracker |
| [`editDistance.java`](./editDistance.java) | 🟡 Medium | O(M×N) time \| O(min(M,N)) space | Space-optimized Levenshtein 2D DP with `prevDiag` |
| [`wordBreak.java`](./wordBreak.java) | 🟡 Medium | O(N · L²) time \| O(N + W) space | 1D DP `dp[i]` checks `dp[j]` + `HashSet` substring match |
| [`houseRobber.java`](./houseRobber.java) | 🟡 Medium | O(N) time \| O(1) space | 1D DP: `current = max(prev1, prev2 + nums[i])` |
| [`houseRobber2.java`](./houseRobber2.java) | 🟡 Medium | O(N) time \| O(1) space | Circular DP: `max(rob[0..n-2], rob[1..n-1])` |
| [`gasStation.java`](./gasStation.java) | 🟡 Medium | O(N) time \| O(1) space | Total check + reset `startIndex` when `currentGas < 0` |
| [`jumpGame.java`](./jumpGame.java) | 🟡 Medium | O(N) time \| O(1) space | Track `maxReach`; fail if `i > maxReach` |
| [`jumpGame2.java`](./jumpGame2.java) | 🟡 Medium | O(N) time \| O(1) space | Greedy BFS levels; jump when `i == currentEnd` |
| [`maxProductSubArray.java`](./maxProductSubArray.java) | 🟡 Medium | O(N) time \| O(1) space | Modified Kadane's: track `currMax` and `currMin` |
| [`maxSubArray.java`](./maxSubArray.java) | 🟡 Medium | O(N) time \| O(1) space | Kadane's: reset `currentSum` on negative runs |

---

## 9. 🗳️ Voting, Permutation & Combinatorial Tricks

| File | Difficulty | Complexity | Essence |
| :--- | :---: | :--- | :--- |
| [`majorityElement.java`](./majorityElement.java) | 🟢 Easy | O(N) time \| O(1) space | Boyer-Moore voting — cancel non-candidates |
| [`majorityElement2.java`](./majorityElement2.java) | 🟡 Medium | O(N) time \| O(1) space | Extended Boyer-Moore (2 candidates) + verify pass (`> N/3`) |
| [`nextPermutation.java`](./nextPermutation.java) | 🟡 Medium | O(N) time \| O(1) space | Find pivot → swap with next larger → reverse suffix |

---

## 10. 🔢 Math & Number Theory

| File | Difficulty | Complexity | Essence |
| :--- | :---: | :--- | :--- |
| [`isprime.java`](./isprime.java) | 🟢 Easy | O(√N) | Trial division up to √N |
| [`armStrNum.java`](./armStrNum.java) | 🟢 Easy | O(D · 10^D) | Sum of D-th powers of digits |
| [`ncr.java`](./ncr.java) | 🟢 Easy | O(r) | Combinations nCr = n! / (r!(n−r)!) |

---

## 11. ✨ Pattern Printing & Geometry

| File | Difficulty | Essence |
| :--- | :---: | :--- |
| [`dimPat.java`](./dimPat.java) | 🟢 Easy | Symmetrical diamond for odd height N |
| [`contCharPat.java`](./contCharPat.java) | 🟢 Easy | Cyclic alphabet wrapper (Z → A) |
| [`charPat.java`](./charPat.java) | 🟢 Easy | 2D character box patterns |
| [`priNum.java`](./priNum.java) | 🟢 Easy | Line i prints from i down to 1 |
| [`rigAnFib.java`](./rigAnFib.java) | 🟢 Easy | Fibonacci sequence arranged triangularly |
| [`arrBuilding.java`](./arrBuilding.java) | 🟢 Easy | Vertical asterisk bar chart visualization |

---

## ✅ Summary

| Category | Easy | Medium | Hard | Total |
| :--- | :---: | :---: | :---: | :---: |
| Array Basics & Linear Scans | 10 | 1 | — | 11 |
| Two Pointers & Pair/Triplet | 4 | 8 | 1 | 13 |
| Binary Search | 2 | 8 | 2 | 12 |
| Sliding Window | — | 5 | 2 | 7 |
| Prefix Sums & Hashing | 4 | 7 | 1 | 12 |
| 2D Matrix & Grids | — | 9 | — | 9 |
| Intervals & Sorting | 1 | 6 | — | 7 |
| Greedy & Kadane's | 3 | 15 | 1 | 19 |
| Voting / Permutation Tricks | 1 | 2 | — | 3 |
| Math & Number Theory | 3 | — | — | 3 |
| Pattern Printing & Geometry | 6 | — | — | 6 |
| **Total** | **35** | **61** | **7** | **103** |
