# 88. Merge Sorted Array

- **Category:** Array / String
- **Difficulty:** Easy
- **LeetCode Link:** [Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/)
- **Java Solution:** [MergeSortedArraySolution.java](./MergeSortedArraySolution.java)

## Problem Statement

Given two non-decreasing integer arrays `destination` and `incoming`, along with valid element counts `destCount` and `incomingCount`, merge `incoming` into `destination` in-place so the combined array remains sorted in non-decreasing order.

`destination` has total capacity `destCount + incomingCount`, where the trailing `incomingCount` positions hold placeholder zeros.

## Unique Examples

### Example 1
- **Input:** `destination = [4, 9, 15, 0, 0, 0, 0]`, `destCount = 3`, `incoming = [2, 7, 15, 22]`, `incomingCount = 4`
- **Output:** `[2, 4, 7, 9, 15, 15, 22]`
- **Explanation:** Merging `[4, 9, 15]` and `[2, 7, 15, 22]` preserves duplicate `15` values in sorted order.

### Example 2
- **Input:** `destination = [42]`, `destCount = 1`, `incoming = []`, `incomingCount = 0`
- **Output:** `[42]`
- **Explanation:** `incoming` is empty, so `destination` stays unchanged.

### Example 3
- **Input:** `destination = [0, 0]`, `destCount = 0`, `incoming = [-5, 8]`, `incomingCount = 2`
- **Output:** `[-5, 8]`
- **Explanation:** `destination` has zero active elements; all items are copied from `incoming`.

## Approach

Fill `destination` **from right to left** using three indices (`destTail`, `incomingTail`, and `writeCursor`):
1. Compare the largest unplaced elements from both arrays.
2. Place the larger one at `writeCursor` and move its pointer backward.
3. Stop once `incomingTail < 0` (any remaining elements in `destination` are already in their final positions).

## Complexity

- **Time Complexity:** `O(m + n)`
- **Space Complexity:** `O(1)`
