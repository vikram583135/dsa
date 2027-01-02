# 🧠 Data Structures & Algorithms (DSA) Interactive Master Guide

<div align="center">

![Java](https://img.shields.io/badge/Language-Java_17+-orange?style=for-the-badge&logo=java)
![Total Problems](https://img.shields.io/badge/Problems_Solved-100+-blue?style=for-the-badge)
![Easy](https://img.shields.io/badge/Easy-32-brightgreen?style=for-the-badge)
![Medium](https://img.shields.io/badge/Medium-61-yellow?style=for-the-badge)
![Hard](https://img.shields.io/badge/Hard-7-red?style=for-the-badge)
![License](https://img.shields.io/badge/License-MIT-purple?style=for-the-badge)

**A structured, pattern-based repository of DSA implementations in Java with time/space complexities, intuitive walkthroughs, and an interactive study tracker.**

[📌 Learning Roadmap](#-interactive-learning-roadmap) • [🎯 Pattern Matrix](#-pattern-decision-matrix) • [🚀 Problem Catalog](#-interactive-problem-catalog) • [💻 How to Run](#-how-to-compile--run)

</div>

---

## 📊 Preparation Progress Tracker

Use the interactive checkboxes below to track your preparation journey. *(You can tick/untick these directly on GitHub!)*

```text
Progress: [████████████████████████████████████████] 100 / 100 Problems Ready
```

- [ ] **Phase 1: Basic Mastery** (Math, Patterns, Basic Arrays) — `17/17`
- [ ] **Phase 2: Core Two-Pointers & Binary Search** — `25/25`
- [ ] **Phase 3: Prefix Sums, HashMaps & Sliding Window** — `19/19`
- [ ] **Phase 4: 2D Matrix & Intervals** — `16/16`
- [ ] **Phase 5: Greedy, Permutations & Hard Challenges** — `25/25`

---

## 📌 Interactive Learning Roadmap

Follow this dependency path to build intuition from ground up:

```mermaid
flowchart TD
    subgraph S1["Phase 1: Foundations"]
        A["Math & Number Theory<br/>(Primes, Armstrong, nCr)"]
        B["Pattern Printing & Logic<br/>(Diamonds, Cyclic Chars, Fibonacci)"]
        C["Array Basics & Scans<br/>(Max, 2nd Max, Array Math)"]
    end

    subgraph S2["Phase 2: Two Pointers & Searching"]
        D["Two / Three Pointers<br/>(Dutch Flag, 3Sum, 4Sum, Container)"]
        E["Binary Search<br/>(Rotated Array, 2D Matrix, Peak)"]
    end

    subgraph S3["Phase 3: Subarrays & Windows"]
        F["Prefix Sums & Hashing<br/>(Subarray Sum = K, Longest Consec)"]
        G["Sliding Window<br/>(Longest Non-Repeating Substring)"]
    end

    subgraph S4["Phase 4: Advanced Arrays & Grids"]
        H["Matrix Transformations<br/>(Rotate 90°, Spiral Order)"]
        I["Intervals & Merging<br/>(Merge Intervals)"]
    end

    subgraph S5["Phase 5: Hard & Greedy"]
        J["Trapping Rain Water & Kadane's<br/>(Peak In-place Optimizations)"]
    end

    A --> C
    B --> C
    C --> D
    C --> E
    D --> F
    E --> G
    F --> H
    G --> I
    H --> J
    I --> J
```

---

## 🎯 Pattern Decision Matrix

Quick lookup guide for competitive programming and technical interviews:

| If the problem involves... | Consider this Pattern | Target Complexity | Example Problem |
| :--- | :--- | :---: | :--- |
| Sorted array with pairs/triplets | **Two Pointers** | $\mathcal{O}(N)$ or $\mathcal{O}(N^2)$ | [`threeSum.java`](./threeSum.java) |
| Sorted array with pair summing to target | **Opposite-End Two Pointers** | $\mathcal{O}(N)$ | [`twoSumSorted.java`](./twoSumSorted.java) |
| Find single duplicate in `[1, N-1]` without modifying array | **Floyd's Tortoise & Hare Cycle Detection** | $\mathcal{O}(N)$ | [`findDuplicate.java`](./findDuplicate.java) |
| Partition / move zeroes in-place keeping order | **Read-Write Two Pointers** | $\mathcal{O}(N)$ | [`moveZeroes.java`](./moveZeroes.java) |
| Palindrome verification ignoring non-alphanumeric | **Inward Two Pointers** | $\mathcal{O}(N)$ | [`validPalindrome.java`](./validPalindrome.java) |
| Longest palindromic substring | **Expand Around Center Pointers** | $\mathcal{O}(N^2)$ | [`longestPalindrome.java`](./longestPalindrome.java) |
| Sorted or monotonic sequence looking for target/peak | **Binary Search** | $\mathcal{O}(\log N)$ | [`searchRotatedSortedArray.java`](./searchRotatedSortedArray.java) |
| Minimum rate/capacity satisfying monotonic constraint | **Binary Search on Answer Space** | $\mathcal{O}(N \log M)$ | [`minEatingSpeed.java`](./minEatingSpeed.java) |
| Minimum ship capacity for sequential D-day load | **Binary Search on Capacity Range** | $\mathcal{O}(N \log S)$ | [`shipWithinDays.java`](./shipWithinDays.java) |
| Minimize largest subarray sum across K splits | **Binary Search + Greedy Partition** | $\mathcal{O}(N \log S)$ | [`splitArrayLargestSum.java`](./splitArrayLargestSum.java) |
| Unique element in sorted array of pairs | **Even-Index Parity Binary Search** | $\mathcal{O}(\log N)$ | [`singleNonDuplicate.java`](./singleNonDuplicate.java) |
| Median of two sorted arrays | **Partition Binary Search** | $\mathcal{O}(\log \min(M, N))$ | [`medianTwoSortedArrays.java`](./medianTwoSortedArrays.java) |
| Integer square root | **Binary Search on the Answer** | $\mathcal{O}(\log N)$ | [`sqrtX.java`](./sqrtX.java) |
| Insertion position in a sorted array | **Lower Bound Binary Search** | $\mathcal{O}(\log N)$ | [`searchInsert.java`](./searchInsert.java) |
| Minimum element in rotated sorted array | **Pivot Boundary Binary Search** | $\mathcal{O}(\log N)$ | [`findMinRotated.java`](./findMinRotated.java) |
| First & last occurrence in sorted array | **Dual Boundary Binary Search** | $\mathcal{O}(\log N)$ | [`searchRange.java`](./searchRange.java) |
| Contiguous substring or subarray with constraints | **Sliding Window** | $\mathcal{O}(N)$ | [`longestSubstringWithoutRepeating.java`](./longestSubstringWithoutRepeating.java) |
| Minimal length subarray with sum $\ge$ target | **Dynamic Sliding Window** | $\mathcal{O}(N)$ | [`minSubArrayLen.java`](./minSubArrayLen.java) |
| Minimum window containing all target characters | **Sliding Window + Character Frequency Match** | $\mathcal{O}(M + N)$ | [`minWindow.java`](./minWindow.java) |
| Longest substring with $\le K$ character replacements | **Frequency Counter Sliding Window** | $\mathcal{O}(N)$ | [`characterReplacement.java`](./characterReplacement.java) |
| Longest subarray of 1s flipping at most $K$ zeroes | **Zero-Budget Sliding Window** | $\mathcal{O}(N)$ | [`longestOnes.java`](./longestOnes.java) |
| Maximum value in every fixed-size sliding window | **Monotonic Decreasing Deque** | $\mathcal{O}(N)$ | [`maxSlidingWindow.java`](./maxSlidingWindow.java) |
| Permutation / anagram of string as substring | **Fixed Sliding Window + Match Array** | $\mathcal{O}(N)$ | [`checkInclusion.java`](./checkInclusion.java) |
| Pair summing to target (indices required) | **Complement Hash Map Lookup** | $\mathcal{O}(N)$ | [`twoSum.java`](./twoSum.java) |
| Continuous subarray sums or frequency matching | **Prefix Sum + HashMap** | $\mathcal{O}(N)$ | [`subArraySumK.java`](./subArraySumK.java) |
| Count subarrays with sum divisible by $K$ | **Prefix Sum + Normalized Modulo Frequency** | $\mathcal{O}(N)$ | [`subarraySumDivByK.java`](./subarraySumDivByK.java) |
| Longest balanced subarray of equal 0s and 1s | **Prefix Balance + First-Index Map** | $\mathcal{O}(N)$ | [`findMaxLength.java`](./findMaxLength.java) |
| Grouping anagrams / character frequencies | **Sorted String / Frequency Key** | $\mathcal{O}(N \cdot K \log K)$ | [`groupAnagrams.java`](./groupAnagrams.java) |
| Checking if two strings are anagrams | **26-Char Frequency Balance** | $\mathcal{O}(N)$ | [`validAnagram.java`](./validAnagram.java) |
| Top K most frequent elements | **HashMap + Frequency Bucket Sort** | $\mathcal{O}(N)$ | [`topKFrequent.java`](./topKFrequent.java) |
| Unsorted elements where order is not required | **HashSet Lookup** | $\mathcal{O}(N)$ | [`longestConsecutive.java`](./longestConsecutive.java) |
| Detecting duplicate elements in unsorted array | **HashSet Early Exit** | $\mathcal{O}(N)$ | [`containsDuplicate.java`](./containsDuplicate.java) |
| Smallest missing positive integer in-place | **Cyclic Sort / Index Hashing** | $\mathcal{O}(N)$ | [`firstMissingPositive.java`](./firstMissingPositive.java) |
| Grid manipulation without auxiliary storage | **In-Place Transposition** | $\mathcal{O}(N^2)$ | [`rotateMatrix.java`](./rotateMatrix.java) |
| Zeroing rows/columns in-place | **First Row & Col As Markers** | $\mathcal{O}(M \times N)$ | [`setMatrixZeroes.java`](./setMatrixZeroes.java) |
| Grid path combinations from top-left to bottom-right | **1D Rolling Array DP** | $\mathcal{O}(M \times N)$ | [`uniquePaths.java`](./uniquePaths.java) |
| Minimum cost path in weighted 2D grid | **1D Rolling Array Grid DP** | $\mathcal{O}(M \times N)$ | [`minPathSum.java`](./minPathSum.java) |
| Counting connected components in a 2D grid | **In-Place Grid DFS Flood Fill** | $\mathcal{O}(M \times N)$ | [`numIslands.java`](./numIslands.java) |
| Largest connected component area in a 2D grid | **In-Place Grid DFS Area Count** | $\mathcal{O}(M \times N)$ | [`maxAreaOfIsland.java`](./maxAreaOfIsland.java) |
| Multi-source level-order spread on a 2D grid | **Multi-Source Grid BFS** | $\mathcal{O}(M \times N)$ | [`rottingOranges.java`](./rottingOranges.java) |
| Search in row- and column-sorted 2D matrix | **Staircase Elimination (Top-Right)** | $\mathcal{O}(M + N)$ | [`search2DMatrix2.java`](./search2DMatrix2.java) |
| Overlapping time ranges, meetings, or segments | **Sorting by Start Time** | $\mathcal{O}(N \log N)$ | [`mergeIntervals.java`](./mergeIntervals.java) |
| Insert interval into sorted non-overlapping list | **Linear Merge & Scan** | $\mathcal{O}(N)$ | [`insertInterval.java`](./insertInterval.java) |
| Minimizing interval overlaps / scheduling | **Greedy Sort by End Time** | $\mathcal{O}(N \log N)$ | [`eraseOverlapIntervals.java`](./eraseOverlapIntervals.java) |
| Peak concurrent meetings / minimum rooms | **Chronological Two-Pointer Sweep** | $\mathcal{O}(N \log N)$ | [`minMeetingRooms.java`](./minMeetingRooms.java) |
| Check if any two intervals overlap | **Sort by Start + Adjacent Check** | $\mathcal{O}(N \log N)$ | [`canAttendMeetings.java`](./canAttendMeetings.java) |
| Minimum points/arrows to pierce all intervals | **Greedy Sort by End (Touching Counts)** | $\mathcal{O}(N \log N)$ | [`findMinArrowShots.java`](./findMinArrowShots.java) |
| Range capacity check across overlapping trips | **Difference Array Sweep** | $\mathcal{O}(N + M)$ | [`carPooling.java`](./carPooling.java) |
| Best time to buy & sell stock (single pass) | **Greedy Running Minimum** | $\mathcal{O}(N)$ | [`maxProfit.java`](./maxProfit.java) |
| Largest/smallest subarray sum on linear sequence | **Kadane's Greedy Scan** | $\mathcal{O}(N)$ | [`maxSubArray.java`](./maxSubArray.java) |
| Maximum product of contiguous subarray | **Modified Kadane's (Max/Min Swap)** | $\mathcal{O}(N)$ | [`maxProductSubArray.java`](./maxProductSubArray.java) |
| Minimum cost to climb stairs | **Rolling 1D DP** | $\mathcal{O}(N)$ | [`minCostClimbingStairs.java`](./minCostClimbingStairs.java) |
| Step combinations with 1 or 2 step choices | **1D Fibonacci State Transition DP** | $\mathcal{O}(N)$ | [`climbStairs.java`](./climbStairs.java) |
| Counting digit-to-letter decoding combinations | **1D State Transition DP** | $\mathcal{O}(N)$ | [`numDecodings.java`](./numDecodings.java) |
| Non-adjacent element maximization | **1D State Transition DP** | $\mathcal{O}(N)$ | [`houseRobber.java`](./houseRobber.java) |
| Non-adjacent element maximization (circular array) | **Split Linear 1D DP** | $\mathcal{O}(N)$ | [`houseRobber2.java`](./houseRobber2.java) |
| Fewest coins / unbounded knapsack | **Bottom-Up 1D DP** | $\mathcal{O}(N \cdot \text{amount})$ | [`coinChange.java`](./coinChange.java) |
| Counting coin combinations for target amount | **Unbounded Knapsack 1D DP** | $\mathcal{O}(N \cdot \text{amount})$ | [`coinChange2.java`](./coinChange2.java) |
| Equal-sum subset partitioning (0/1 knapsack) | **Backward 1D Subset Sum DP** | $\mathcal{O}(N \cdot \text{sum})$ | [`canPartition.java`](./canPartition.java) |
| Longest strictly increasing subsequence | **Patience Sorting + Binary Search** | $\mathcal{O}(N \log N)$ | [`lengthOfLIS.java`](./lengthOfLIS.java) |
| Longest common subsequence between two strings | **Space-Optimized 2D DP** | $\mathcal{O}(M \times N)$ | [`longestCommonSubsequence.java`](./longestCommonSubsequence.java) |
| Minimum edit operations between two strings | **Space-Optimized 2D Levenshtein DP** | $\mathcal{O}(M \times N)$ | [`editDistance.java`](./editDistance.java) |
| String segmentation using dictionary words | **1D DP + HashSet Lookup** | $\mathcal{O}(N \cdot L^2)$ | [`wordBreak.java`](./wordBreak.java) |
| Array jumping / reachability | **Greedy Max Reach** | $\mathcal{O}(N)$ | [`jumpGame.java`](./jumpGame.java) |
| Minimum jumps to reach end of array | **Greedy BFS Window Jump** | $\mathcal{O}(N)$ | [`jumpGame2.java`](./jumpGame2.java) |
| Circular route with fuel & cost | **Greedy Deficit Reset** | $\mathcal{O}(N)$ | [`gasStation.java`](./gasStation.java) |
| Neighbor-relative minimum allocation (two-sided constraint) | **Two-Pass Greedy** | $\mathcal{O}(N)$ | [`candy.java`](./candy.java) |
| Elements appearing more than $\lfloor N/3 \rfloor$ times | **Extended Boyer-Moore Voting** | $\mathcal{O}(N)$ | [`majorityElement2.java`](./majorityElement2.java) |
| Elevation bars trapping liquid | **Dual Boundary Pointers** | $\mathcal{O}(N)$ | [`trappingRainWater.java`](./trappingRainWater.java) |

---

## 🚀 Interactive Problem Catalog

<details open>
<summary><h3>1. 🎯 Two Pointers & Multi-Pointers (13 Problems)</h3></summary>

> **Pattern Essence:** Advance two or more indices towards each other or in lockstep to avoid quadratic brute-force loops.

- [ ] **[Find the Duplicate Number](./findDuplicate.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Treat <code>i → nums[i]</code> as a linked list. A duplicate creates a cycle whose entrance is the repeated value. Find the meeting point with slow/fast pointers, then reset <code>slow = nums[0]</code> and advance both by one step until they meet.
    </details>

- [ ] **[Two Sum II - Input Array Is Sorted](./twoSumSorted.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Initialize pointers at both ends (<code>left = 0</code>, <code>right = n - 1</code>). If <code>nums[left] + nums[right] == target</code>, return 1-based indices; if the sum is too small, increment <code>left++</code>; if too large, decrement <code>right--</code>.
    </details>

- [ ] **[Move Zeroes](./moveZeroes.java)** `🟢 Easy`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Maintain a write pointer <code>insertPos</code>. Scan the array with read pointer <code>i</code>; whenever <code>nums[i] != 0</code>, swap <code>nums[insertPos]</code> and <code>nums[i]</code> and increment <code>insertPos++</code>.
    </details>

- [ ] **[Valid Palindrome](./validPalindrome.java)** `🟢 Easy`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Use two pointers from both ends (<code>left</code> and <code>right</code>). Skip non-alphanumeric characters with <code>Character.isLetterOrDigit()</code>, and compare lowercase characters. Return <code>false</code> on any mismatch.
    </details>

- [ ] **[Longest Palindromic Substring](./longestPalindrome.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N^2)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Treat each position and pair as a potential center (odd and even lengths). Use two pointers expanding outward (<code>left--</code>, <code>right++</code>) as long as characters match, tracking the maximum palindrome length found.
    </details>

- [ ] **[Sort Array of 0s, 1s, and 2s](./sort012.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Use the <i>Dutch National Flag algorithm</i> with three pointers: <code>low</code>, <code>mid</code>, and <code>high</code>. Elements before <code>low</code> are 0, after <code>high</code> are 2, and between <code>low</code> and <code>mid</code> are 1.
    </details>

- [ ] **[Container With Most Water](./containerWithMostWater.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Place pointers at opposite ends. The area is bounded by the shorter line; to find a larger area, shift the pointer corresponding to the shorter height inward.
    </details>

- [ ] **[3Sum (Triplets with Sum = 0)](./threeSum.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N^2)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Sort array first. Fix <code>nums[i]</code> and run two-pointer scan for the remaining two numbers. Skip adjacent equal numbers to prevent duplicate triplets.
    </details>

- [ ] **[4Sum (Quadruplets with Sum = Target)](./fourSum.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N^3)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Sort array and use two nested loops for the first two values, followed by two pointers for the remaining pair. Use 64-bit <code>long</code> to avoid integer overflow.
    </details>

- [ ] **[Trapping Rain Water](./trappingRainWater.java)** `🔴 Hard`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Maintain <code>leftMax</code> and <code>rightMax</code>. Process whichever boundary is smaller, adding <code>(boundaryMax - currentHeight)</code> to total trapped water.
    </details>

- [ ] **[Pairs with Difference K](./diffPairs.java)** `🟢 Easy`
  - **Complexity:** $\mathcal{O}(N \log N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Sort or utilize a hash table to find pairs $(i, j)$ satisfying $|arr[i] - arr[j]| = K$.
    </details>

- [ ] **[Divisible Sum Pairs](./diviSUmPairMain.java)** `🟢 Easy`
  - **Complexity:** $\mathcal{O}(N^2)$ / $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Count pairs where $(arr[i] + arr[j]) \pmod K == 0$.
    </details>

- [ ] **[Geometric Progression Triplets](./triplet.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N^3)$ / $\mathcal{O}(N^2)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Check for GP validity $b^2 = a \cdot c$ using 64-bit integers to prevent numerical overflow.
    </details>

[⬆ Back to Top](#-data-structures--algorithms-dsa-interactive-master-guide)
</details>

---

<details open>
<summary><h3>2. 🔍 Binary Search (12 Problems)</h3></summary>

> **Pattern Essence:** Halve the search domain each iteration on sorted arrays, partitioned spaces, or monotonic answer ranges.

- [ ] **[Median of Two Sorted Arrays](./medianTwoSortedArrays.java)** `🔴 Hard`
  - **Complexity:** $\mathcal{O}(\log \min(M, N))$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Binary search the partition index <code>cut1</code> in the smaller array so the combined left half has <code>(M + N + 1) / 2</code> elements. A valid partition satisfies <code>left1 &le; right2</code> and <code>left2 &le; right1</code>; use <code>Integer.MIN_VALUE</code>/<code>MAX_VALUE</code> sentinels for empty sides.
    </details>

- [ ] **[Single Element in a Sorted Array](./singleNonDuplicate.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(\log N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Before the unique element, pairs start at even indices. Force <code>mid</code> to be even (<code>if (mid % 2 == 1) mid--</code>): if <code>nums[mid] == nums[mid + 1]</code>, the unique element lies to the right (<code>low = mid + 2</code>); otherwise <code>high = mid</code>.
    </details>

- [ ] **[Split Array Largest Sum](./splitArrayLargestSum.java)** `🔴 Hard`
  - **Complexity:** $\mathcal{O}(N \log S)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Binary search the minimized largest sum over <code>[max(nums), sum(nums)]</code>. Greedily partition the array into contiguous subarrays with sum $\le \text{mid}$; if the count of subarrays is $\le K$, try a smaller bound.
    </details>

- [ ] **[Capacity To Ship Packages Within D Days](./shipWithinDays.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N \log S)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Binary search the ship capacity between <code>max(weights)</code> and <code>sum(weights)</code>. For each candidate <code>mid</code>, greedily count days needed to ship packages in order; if $\le D$, try a smaller capacity.
    </details>

- [ ] **[Koko Eating Bananas](./minEatingSpeed.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N \log(\max))$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Binary search the eating speed $K$ over $[1, \max(piles)]$. For a candidate speed <code>mid</code>, compute total hours using ceiling division <code>(pile + mid - 1) / mid</code>; if total hours $\le H$, try a smaller speed.
    </details>

- [ ] **[Integer Square Root](./sqrtX.java)** `🟢 Easy`
  - **Complexity:** $\mathcal{O}(\log N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Binary search for the largest integer whose square does not exceed the input. Use a wider integer type for the multiplication.
    </details>

- [ ] **[Search Insert Position](./searchInsert.java)** `🟢 Easy`
  - **Complexity:** $\mathcal{O}(\log N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Use binary search to find the first position whose value is at least the target; the array length is the insertion position when all values are smaller.
    </details>

- [ ] **[Find Minimum in Rotated Sorted Array](./findMinRotated.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(\log N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Compare <code>nums[mid]</code> with <code>nums[high]</code>. If <code>nums[mid] > nums[high]</code>, the minimum lies strictly in the right half (<code>low = mid + 1</code>). Otherwise, the right half is sorted and the inflection/minimum is at <code>mid</code> or to its left (<code>high = mid</code>).
    </details>

- [ ] **[First and Last Position of Element in Sorted Array](./searchRange.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(\log N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Run two separate binary searches: one that continues searching to the left (<code>high = mid - 1</code>) upon finding <code>target</code> to locate the first occurrence, and another that continues searching to the right (<code>low = mid + 1</code>) to find the last occurrence.
    </details>

- [ ] **[Search in Rotated Sorted Array](./searchRotatedSortedArray.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(\log N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    At any <code>mid</code>, one half is always strictly sorted. Determine which half is sorted, then check if <code>target</code> falls in that interval to discard the other half.
    </details>

- [ ] **[Search a 2D Matrix](./search2DMatrix.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(\log(M \times N))$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Treat the matrix as a virtual 1D sorted array of length $M \times N$. Map <code>mid</code> to 2D indices via <code>row = mid / N</code> and <code>col = mid % N</code>.
    </details>

- [ ] **[Find Peak Element](./findPeakElement.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(\log N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Compare <code>nums[mid]</code> with <code>nums[mid + 1]</code>. If <code>nums[mid] > nums[mid+1]</code>, a peak must exist on the left slope; otherwise it exists on the right slope.
    </details>

[⬆ Back to Top](#-data-structures--algorithms-dsa-interactive-master-guide)
</details>

---

<details open>
<summary><h3>3. 🪟 Sliding Window (7 Problems)</h3></summary>

> **Pattern Essence:** Expand and contract dynamic windows to track contiguous substring/subarray properties in single passes.

- [ ] **[Sliding Window Maximum](./maxSlidingWindow.java)** `🔴 Hard`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(K)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Store indices in a monotonic decreasing <code>Deque</code>. Evict out-of-window indices from the front and pop smaller values from the back before pushing the current index; the front always holds the current window maximum.
    </details>

- [ ] **[Max Consecutive Ones III](./longestOnes.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Expand <code>right</code> and count zeroes inside the window. Whenever <code>zeroes &gt; k</code>, shrink from <code>left</code> until the zero count is back at most <code>k</code>, tracking the maximum window length.
    </details>

- [ ] **[Minimum Window Substring](./minWindow.java)** `🔴 Hard`
  - **Complexity:** $\mathcal{O}(M + N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Expand <code>right</code> while accumulating character frequencies until all distinct characters in $t$ are covered (<code>formed == required</code>). Then contract from <code>left</code> to find the minimal window while maintaining coverage.
    </details>

- [ ] **[Permutation in String](./checkInclusion.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N_1 + N_2)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Maintain frequency counts of <code>s1</code> and a fixed window of size <code>|s1|</code> in <code>s2</code>. Track the number of matching character frequencies (out of 26); slide the window by 1 each step and return <code>true</code> immediately if <code>matches == 26</code>.
    </details>

- [ ] **[Longest Repeating Character Replacement](./characterReplacement.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Maintain a 26-size frequency array and <code>maxFreq</code> of any single character in the current window. If <code>(right - left + 1) - maxFreq > k</code>, more than <code>k</code> replacements are needed, so shrink from left by incrementing <code>left</code> and decrementing <code>count[s[left]]</code>.
    </details>

- [ ] **[Longest Substring Without Repeating Characters](./longestSubstringWithoutRepeating.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(\min(N, \Sigma))$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Store the last seen index of each character in a map. When duplicate character <code>c</code> appears in the window, jump <code>left = lastSeen[c] + 1</code>.
    </details>

- [ ] **[Minimum Size Subarray Sum](./minSubArrayLen.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Expand the window by advancing <code>right</code> and accumulating <code>currentSum</code>. Whenever <code>currentSum >= target</code>, update the minimal length and shrink the window from the left by subtracting <code>nums[left++]</code>.
    </details>

[⬆ Back to Top](#-data-structures--algorithms-dsa-interactive-master-guide)
</details>

---

<details open>
<summary><h3>4. ⚡ Prefix Sums & Hashing (12 Problems)</h3></summary>

> **Pattern Essence:** Cumulative aggregations enable $\mathcal{O}(1)$ range queries and frequency-based subarray identification.

- [ ] **[Subarray Sums Divisible by K](./subarraySumDivByK.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(K)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Two prefixes with the same remainder modulo <code>K</code> define a subarray whose sum is divisible by <code>K</code>. Normalize negative remainders via <code>((sum % K) + K) % K</code> and count prior matches in a frequency array seeded with <code>freq[0] = 1</code>.
    </details>

- [ ] **[First Missing Positive](./firstMissingPositive.java)** `🔴 Hard`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Use cyclic sort to swap each value <code>v</code> in <code>[1, N]</code> into index <code>v - 1</code>. Then scan left to right; the first index where <code>nums[i] != i + 1</code> yields the answer (or <code>N + 1</code> if all match).
    </details>

- [ ] **[Contiguous Array](./findMaxLength.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(N)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Treat <code>0</code> as <code>-1</code> and maintain a running prefix balance. Store only the earliest index each balance appears in a <code>HashMap</code> (seeded with <code>0 → -1</code>); whenever a balance repeats, <code>i - firstIndex.get(balance)</code> is a balanced subarray length.
    </details>

- [ ] **[Valid Anagram](./validAnagram.java)** `🟢 Easy`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Use a 26-element integer array to increment character counts from <code>s</code> and decrement for <code>t</code> in a single pass. Both strings are anagrams if and only if all 26 counts return to 0.
    </details>

- [ ] **[Contains Duplicate](./containsDuplicate.java)** `🟢 Easy`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(N)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Insert elements one by one into a <code>HashSet</code>. If <code>set.add(num)</code> returns <code>false</code>, a duplicate is immediately detected in $\mathcal{O}(1)$ average time.
    </details>

- [ ] **[Top K Frequent Elements](./topKFrequent.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(N)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Count element frequencies with a <code>HashMap</code>, then group numbers into frequency buckets <code>buckets[1..N]</code>. Scan buckets from highest frequency downward to collect the top <code>K</code> elements in linear time.
    </details>

- [ ] **[Two Sum](./twoSum.java)** `🟢 Easy`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(N)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Traverse the array while storing <code>nums[i] -&gt; index</code> in a <code>HashMap</code>. For each element, check if <code>target - nums[i]</code> has already been seen; return the two indices when found.
    </details>

- [ ] **[Group Anagrams](./groupAnagrams.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N \cdot K \log K)$ time \| $\mathcal{O}(N \cdot K)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Sort the characters of each string to form a canonical key (e.g., "eat" -> "aet"). Use a <code>HashMap&lt;String, List&lt;String&gt;&gt;</code> to collect all matching words under the same key.
    </details>

- [ ] **[Subarray Sum Equals K](./subArraySumK.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(N)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Maintain a running sum. If <code>runningSum - K</code> exists in the prefix map, add its frequency to the total count.
    </details>

- [ ] **[Longest Consecutive Sequence](./longestConsecutive.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(N)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Insert all items into a <code>HashSet</code>. Only start counting streaks when <code>num - 1</code> is not in the set to guarantee linear overall work.
    </details>

- [ ] **[Product of Array Except Self](./productExceptSelf.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ auxiliary space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Compute prefix products in a forward pass, then multiply by a running suffix product in a backward pass without division.
    </details>

- [ ] **[Sum of Array Except Self](./sumArrExpSelf.java)** `🟢 Easy`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Calculate total array sum first, then assign <code>result[i] = totalSum - nums[i]</code>.
    </details>

[⬆ Back to Top](#-data-structures--algorithms-dsa-interactive-master-guide)
</details>

---

<details open>
<summary><h3>5. 🔄 2D Matrix & Grids (9 Problems)</h3></summary>

> **Pattern Essence:** Transform and traverse 2D arrays with constant space in-place manipulation.

- [ ] **[Search a 2D Matrix II](./search2DMatrix2.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(M + N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Start at the top-right corner (<code>row = 0, col = N - 1</code>). If the current value is greater than <code>target</code>, move left (<code>col--</code>) to discard that column; if smaller, move down (<code>row++</code>) to discard that row.
    </details>

- [ ] **[Rotting Oranges](./rottingOranges.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(M \times N)$ time \| $\mathcal{O}(M \times N)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Enqueue all initially rotten oranges (<code>2</code>) into a queue and count fresh oranges (<code>1</code>). Run level-order multi-source BFS where each level represents 1 minute, infecting adjacent fresh cells until none remain or the queue empties.
    </details>

- [ ] **[Number of Islands](./numIslands.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(M \times N)$ time \| $\mathcal{O}(M \times N)$ stack space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Scan the grid; whenever an unvisited land cell (<code>'1'</code>) is found, increment the island counter and launch DFS in 4 directions to sink the entire connected island to <code>'0'</code> in-place.
    </details>

- [ ] **[Max Area of Island](./maxAreaOfIsland.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(M \times N)$ time \| $\mathcal{O}(M \times N)$ stack space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Scan the grid; for each land cell (<code>1</code>), run DFS that sinks visited cells to <code>0</code> and returns <code>1 + sum(4 neighbors)</code>. Track the maximum area returned across all islands.
    </details>

- [ ] **[Minimum Path Sum](./minPathSum.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(M \times N)$ time \| $\mathcal{O}(N)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Initialize a 1D array <code>dp</code> of size $N$ with the cumulative sum of the first row. For each subsequent row, update <code>dp[0] += grid[i][0]</code> and then <code>dp[j] = grid[i][j] + min(dp[j], dp[j - 1])</code>.
    </details>

- [ ] **[Unique Paths](./uniquePaths.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(M \times N)$ time \| $\mathcal{O}(N)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Initialize a 1D array <code>dp</code> of size $N$ with 1s. For each row from 1 to $M-1$, update each cell <code>dp[j] += dp[j - 1]</code> (representing paths from the top plus paths from the left).
    </details>

- [ ] **[Set Matrix Zeroes](./setMatrixZeroes.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(M \times N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Track whether the first row and first column need to be zeroed with boolean flags. Then use the first row and column as markers for the rest of the matrix. Update cells in a second pass, and finally zero out the first row/column if flagged.
    </details>

- [ ] **[Rotate Matrix by 90° Clockwise](./rotateMatrix.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N^2)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    1. Transpose the matrix across the main diagonal (<code>swap(matrix[i][j], matrix[j][i])</code>).<br/>
    2. Reverse each row horizontally using two pointers.
    </details>

- [ ] **[Spiral Matrix Traversal](./spiralMatrix.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(M \times N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Maintain four boundary pointers (<code>top</code>, <code>bottom</code>, <code>left</code>, <code>right</code>) and simulate inward clockwise steps while updating limits.
    </details>

[⬆ Back to Top](#-data-structures--algorithms-dsa-interactive-master-guide)
</details>

---

<details open>
<summary><h3>6. ⏱️ Intervals & Sorting (7 Problems)</h3></summary>

> **Pattern Essence:** Order intervals chronologically to resolve overlap conflicts in linear sweeps.

- [ ] **[Car Pooling](./carPooling.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N + M)$ time \| $\mathcal{O}(M)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Use a difference array over stops: add <code>passengers</code> at <code>from</code> and subtract at <code>to</code>. Running a prefix sum checks the exact occupancy at each stop (handling drop-offs before pickups) and returns <code>false</code> if it ever exceeds <code>capacity</code>.
    </details>

- [ ] **[Minimum Number of Arrows to Burst Balloons](./findMinArrowShots.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N \log N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Sort intervals by end coordinate using <code>Integer.compare</code> to prevent overflow. Shoot the first arrow at <code>points[0][1]</code>; whenever <code>points[i][0] &gt; arrowPos</code>, shoot a new arrow at <code>points[i][1]</code>.
    </details>

- [ ] **[Meeting Rooms](./canAttendMeetings.java)** `🟢 Easy`
  - **Complexity:** $\mathcal{O}(N \log N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Sort meetings by start time ascending. Scan consecutive pairs; if <code>intervals[i][0] &lt; intervals[i - 1][1]</code>, two meetings overlap and return <code>false</code>. Otherwise return <code>true</code>.
    </details>

- [ ] **[Meeting Rooms II](./minMeetingRooms.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N \log N)$ time \| $\mathcal{O}(N)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Split and sort start times and end times independently. Sweep with two pointers: if <code>starts[s] &lt; ends[e]</code>, allocate a room (<code>used++</code>, <code>s++</code>); otherwise free a room (<code>used--</code>, <code>e++</code>) and track the peak count.
    </details>

- [ ] **[Insert Interval](./insertInterval.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(N)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Traverse linearly in three stages: 1) add intervals ending before <code>newInterval</code> starts, 2) merge overlapping intervals into <code>newInterval</code> by expanding bounds, 3) append remaining intervals after <code>newInterval</code> ends.
    </details>

- [ ] **[Merge Overlapping Intervals](./mergeIntervals.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N \log N)$ time \| $\mathcal{O}(N)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Sort intervals by start coordinate. If current interval overlaps with previous (<code>prev.end >= curr.start</code>), merge by setting <code>prev.end = max(prev.end, curr.end)</code>.
    </details>

- [ ] **[Non-overlapping Intervals](./eraseOverlapIntervals.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N \log N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Sort intervals by end time. If <code>intervals[i][0] < prevEnd</code>, an overlap exists—greedily drop the current interval (increment removal count) to maximize remaining space. Otherwise, update <code>prevEnd = intervals[i][1]</code>.
    </details>

[⬆ Back to Top](#-data-structures--algorithms-dsa-interactive-master-guide)
</details>

---

<details open>
<summary><h3>7. 💡 Greedy, Dynamic Programming & Permutations (22 Problems)</h3></summary>

> **Pattern Essence:** Local optimal choices lead to global solutions with minimal space overhead.

- [ ] **[Candy](./candy.java)** `🔴 Hard`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(N)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Start every child with <code>1</code> candy. Do a left-to-right pass to enforce <code>ratings[i] &gt; ratings[i - 1]</code>, then a right-to-left pass taking <code>max(candies[i], candies[i + 1] + 1)</code> whenever <code>ratings[i] &gt; ratings[i + 1]</code>.
    </details>

- [ ] **[Minimum Cost Climbing Stairs](./minCostClimbingStairs.java)** `🟢 Easy`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    The cheapest way to reach each step comes from one or two steps below. Keep only those two previous costs.
    </details>

- [ ] **[Climbing Stairs](./climbStairs.java)** `🟢 Easy`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Base cases: 1 way for 1 step, 2 ways for 2 steps. Each subsequent step $i$ is reached from step $i-1$ or step $i-2$, yielding <code>curr = prev1 + prev2</code> in $\mathcal{O}(1)$ space.
    </details>

- [ ] **[Decode Ways](./numDecodings.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Track the number of decoding ways for the previous two positions (<code>prev2</code> and <code>prev1</code>). Add <code>prev1</code> if the current single digit is non-zero (1–9), and add <code>prev2</code> if the last two digits form a valid code between 10 and 26.
    </details>

- [ ] **[Best Time to Buy and Sell Stock](./maxProfit.java)** `🟢 Easy`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Maintain <code>minPrice</code> seen so far in a single forward pass. At each day, update <code>maxProfit = max(maxProfit, prices[i] - minPrice)</code> and greedily update <code>minPrice = min(minPrice, prices[i])</code>.
    </details>

- [ ] **[Coin Change](./coinChange.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N \cdot \text{amount})$ time \| $\mathcal{O}(\text{amount})$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Build an array <code>dp[0..amount]</code> initialized with a sentinel (<code>amount + 1</code>). For each amount <code>i</code> and coin denomination, update <code>dp[i] = min(dp[i], dp[i - coin] + 1)</code>.
    </details>

- [ ] **[Coin Change II](./coinChange2.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N \cdot \text{amount})$ time \| $\mathcal{O}(\text{amount})$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Initialize <code>dp[0] = 1</code>. Loop over each <code>coin</code> in the outer loop and iterate <code>x</code> forward from <code>coin</code> to <code>amount</code>, accumulating <code>dp[x] += dp[x - coin]</code>. Iterating coins outside prevents duplicate permutations.
    </details>

- [ ] **[Partition Equal Subset Sum](./canPartition.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N \cdot \text{sum})$ time \| $\mathcal{O}(\text{sum})$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    If total sum is odd, return <code>false</code>. Otherwise, search for a subset summing to <code>target = totalSum / 2</code> using a 1D boolean DP array iterated backward from <code>target</code> down to <code>num</code> so each element is used at most once.
    </details>

- [ ] **[Longest Increasing Subsequence](./lengthOfLIS.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N \log N)$ time \| $\mathcal{O}(N)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Maintain a <code>tails</code> array where <code>tails[k]</code> is the smallest tail of any increasing subsequence of length <code>k + 1</code>. For each element, binary search its insertion position in <code>tails</code> to either extend the longest subsequence or replace an existing tail.
    </details>

- [ ] **[Longest Common Subsequence](./longestCommonSubsequence.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(M \times N)$ time \| $\mathcal{O}(\min(M, N))$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    If <code>text1[i-1] == text2[j-1]</code>, extend the diagonal match (<code>1 + dp[i-1][j-1]</code>); otherwise take <code>max(dp[i-1][j], dp[i][j-1])</code>. Optimize space to a single 1D array using a <code>prevDiag</code> variable.
    </details>

- [ ] **[Edit Distance](./editDistance.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(M \times N)$ time \| $\mathcal{O}(\min(M, N))$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    If <code>word1[i-1] == word2[j-1]</code>, no operation is needed (<code>dp[i-1][j-1]</code>); otherwise take <code>1 + min(replace, delete, insert)</code>. Optimize space to a single 1D array using a <code>prevDiag</code> variable.
    </details>

- [ ] **[Word Break](./wordBreak.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N \cdot L^2)$ time \| $\mathcal{O}(N + W)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Define <code>dp[i]</code> as whether prefix <code>s[0..i)</code> can be segmented using <code>wordDict</code>. Store dictionary words in a <code>HashSet</code>, and for each <code>i</code>, check suffixes of length up to <code>maxWordLen</code> where <code>dp[j]</code> is true and <code>s[j..i)</code> is in the set.
    </details>

- [ ] **[House Robber](./houseRobber.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Maintain two running variables for max loot up to two houses back (<code>prev2</code>) and up to previous house (<code>prev1</code>). At each step, choose <code>current = max(prev1, prev2 + nums[i])</code>.
    </details>

- [ ] **[House Robber II](./houseRobber2.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Since the first and last houses are adjacent in a circle, they cannot both be robbed. Run the linear House Robber 1D DP twice—once on <code>nums[0..n-2]</code> and once on <code>nums[1..n-1]</code>—and return the maximum.
    </details>

- [ ] **[Gas Station](./gasStation.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Keep running <code>currentGas</code> and overall totals. If <code>totalGas < totalCost</code>, the circuit is impossible (return -1). Whenever <code>currentGas < 0</code>, reset <code>startIndex = i + 1</code> and <code>currentGas = 0</code>.
    </details>

- [ ] **[Jump Game](./jumpGame.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Maintain a running <code>maxReach</code>. At each index <code>i</code>, if <code>i > maxReach</code>, return false. Otherwise update <code>maxReach = max(maxReach, i + nums[i])</code> and return true if <code>maxReach >= n - 1</code>.
    </details>

- [ ] **[Jump Game II](./jumpGame2.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Track the farthest index reachable in the current BFS jump window. When the loop reaches <code>currentEnd</code>, increment <code>jumps++</code> and update <code>currentEnd = farthest</code>.
    </details>

- [ ] **[Maximum Product Subarray](./maxProductSubArray.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Maintain both <code>currMax</code> and <code>currMin</code> products ending at the current element. Whenever <code>nums[i] &lt; 0</code>, swap <code>currMax</code> and <code>currMin</code> because multiplying by a negative flips signs.
    </details>

- [ ] **[Maximum Subarray Sum (Kadane's Algorithm)](./maxSubArray.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Accumulate <code>currentSum</code>. Update <code>maxSum = max(maxSum, currentSum)</code>. If <code>currentSum < 0</code>, reset it to 0.
    </details>

- [ ] **[Majority Element (Boyer-Moore Voting)](./majorityElement.java)** `🟢 Easy`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Maintain <code>candidate</code> and <code>count</code>. Increment when matching candidate, decrement when different. Majority element cancels all others.
    </details>

- [ ] **[Majority Element II (N/3 Voting)](./majorityElement2.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    At most two elements can appear more than <code>⌊N / 3⌋</code> times. Track two candidates and counts with triple cancellation in a first pass, then verify their actual counts in a second pass.
    </details>

- [ ] **[Next Permutation](./nextPermutation.java)** `🟡 Medium`
  - **Complexity:** $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ space
  - <details><summary>💡 <b>Quick Hint & Intuition</b></summary>
    Find first decreasing element from right (pivot), swap with element just larger than it from the right, then reverse everything after pivot.
    </details>

[⬆ Back to Top](#-data-structures--algorithms-dsa-interactive-master-guide)
</details>

---

<details open>
<summary><h3>8. 🧱 Array Fundamentals & Linear Traversal (12 Problems)</h3></summary>

> **Pattern Essence:** Core mechanics of indexing, digit math, element comparisons, and single-pass queries.

- [ ] **[Rotate Array by K Steps](./rot.java)** `🟢 Easy` — $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ space (Triple reversal trick)
- [ ] **[Second Largest Element](./secLar.java)** `🟢 Easy` — $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ space (Single pass two-variable tracking)
- [ ] **[Dominant Index (At Least Twice as Large)](./lestTwice.java)** `🟢 Easy` — $\mathcal{O}(N)$ time \| $\mathcal{O}(1)$ space
- [ ] **[Array Adding (Large Number Arithmetic)](./arrAdd.java)** `🟢 Easy` — $\mathcal{O}(\max(N_1, N_2))$ time (Digit carry addition)
- [ ] **[Array Subtracting (Large Number Arithmetic)](./arrSub.java)** `🟡 Medium` — $\mathcal{O}(\max(N_1, N_2))$ time (Digit borrow subtraction)
- [ ] **[Basic Array Operations](./arrOp.java)** `🟢 Easy` — Sum, floor average, and traversal
- [ ] **[Largest Element Index](./arrPr1.java)** `🟢 Easy` — Linear scan for maximum value index
- [ ] **[Count Above Threshold (> 35)](./arrPr2.java)** `🟢 Easy` — Conditional count filter
- [ ] **[Compare Sum of Two Arrays](./arrPr3.java)** `🟢 Easy` — Sum comparison between arrays
- [ ] **[Consecutive Pairs Sum to K](./arrPr4.java)** `🟢 Easy` — Sliding adjacent pair check
- [ ] **[Last Occurrence Index](./lastOcc.java)** `🟢 Easy` — Backward or forward linear search
- [ ] **[All Indices of Target Element](./lenSer1.java)** `🟢 Easy` — 1-based indexing collector

[⬆ Back to Top](#-data-structures--algorithms-dsa-interactive-master-guide)
</details>

---

<details open>
<summary><h3>9. 🔢 Math & Number Theory (3 Problems)</h3></summary>

- [ ] **[Armstrong Numbers in Range](./armStrNum.java)** `🟢 Easy` — Sum of $D$-th powers of digits
- [ ] **[Primality Test](./isprime.java)** `🟢 Easy` — $\mathcal{O}(\sqrt{N})$ trial division
- [ ] **[Combinations (nCr)](./ncr.java)** `🟢 Easy` — Combinatorial computation $\frac{n!}{r!(n-r)!}$

[⬆ Back to Top](#-data-structures--algorithms-dsa-interactive-master-guide)
</details>

---

<details open>
<summary><h3>10. ✨ Pattern Printing & Geometry (6 Problems)</h3></summary>

- [ ] **[Diamond Star Pattern](./dimPat.java)** `🟢 Easy` — Symmetrical diamond for odd height $N$
- [ ] **[Continuous Cyclic Characters](./contCharPat.java)** `🟢 Easy` — Cyclic alphabet wrapper ($Z \rightarrow A$)
- [ ] **[Character Pattern Grid](./charPat.java)** `🟢 Easy` — 2D character box patterns
- [ ] **[Descending Number Pattern](./priNum.java)** `🟢 Easy` — Line $i$ prints from $i$ down to $1$
- [ ] **[Right-Angled Fibonacci Triangle](./rigAnFib.java)** `🟢 Easy` — Fibonacci sequence arranged triangularly
- [ ] **[Array Building Bar Chart](./arrBuilding.java)** `🟢 Easy` — Vertical asterisk bar visualization

[⬆ Back to Top](#-data-structures--algorithms-dsa-interactive-master-guide)
</details>

---

## 💻 How to Compile & Run

All solutions are standalone executable Java programs with standard `main` driver functions.

### Compile Any Problem
```bash
javac sort012.java
```

### Run with Direct Input
```bash
java sort012
# Then provide problem input via terminal
```

### Run with Pipe / Test Cases (PowerShell)
```powershell
echo "5`n2 0 2 1 1 0" | java sort012
# Output: 0 0 1 1 2 2
```

---

<div align="center">
⭐ <i>Star this repository to follow along with daily DSA additions and interview patterns!</i>
</div>
