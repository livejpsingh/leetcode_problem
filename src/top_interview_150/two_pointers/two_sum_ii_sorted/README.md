# 167. Two Sum II - Input Array Is Sorted

- **Category:** Two Pointers
- **Difficulty:** Medium
- **LeetCode Link:** [Two Sum II - Input Array Is Sorted](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/)
- **Java Solution:** [TwoSumIISortedSolution.java](./TwoSumIISortedSolution.java)

## Problem Statement

Given a **1-indexed** array of integers `sortedValues` ordered in non-decreasing sequence, locate two numbers that add up to `targetTotal`. Return their **1-based positions** `[index1, index2]` with `1 <= index1 < index2 <= sortedValues.length` using constant extra space.

## Unique Examples

### Example 1
- **Input:** `sortedValues = [3, 8, 12, 19, 27, 34]`, `targetTotal = 31`
- **Output:** `[3, 4]`
- **Explanation:** `sortedValues[2] + sortedValues[3] = 12 + 19 = 31` (1-based indices `3` and `4`).

### Example 2
- **Input:** `sortedValues = [-15, -4, 0, 5, 9, 20]`, `targetTotal = 5`
- **Output:** `[1, 6]`
- **Explanation:** `-15 + 20 = 5`, found immediately at the outer ends.

### Example 3
- **Input:** `sortedValues = [6, 6, 14, 22]`, `targetTotal = 12`
- **Output:** `[1, 2]`
- **Explanation:** Duplicate sorted values satisfy the target sum.

## Approach

Use **converging two pointers**:
1. Start `leftIdx = 0` and `rightIdx = sortedValues.length - 1`.
2. Compute `currentSum = (long) sortedValues[leftIdx] + sortedValues[rightIdx]` to prevent integer overflow.
3. If `currentSum == targetTotal`, return `[leftIdx + 1, rightIdx + 1]`.
4. If `currentSum < targetTotal`, advance `leftIdx`; otherwise decrement `rightIdx`.

## Complexity

- **Time Complexity:** `O(n)`
- **Space Complexity:** `O(1)`
