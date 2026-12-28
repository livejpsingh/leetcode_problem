# 15. 3Sum

- **Category:** Two Pointers
- **Difficulty:** Medium
- **LeetCode Link:** [3Sum](https://leetcode.com/problems/3sum/)
- **Java Solution:** [ThreeSumSolution.java](./ThreeSumSolution.java)

## Problem Statement

Given an integer array `readings`, return all **unique triplets** `[readings[i], readings[j], readings[k]]` with distinct indices such that their sum equals `0`.

## Unique Examples

### Example 1
- **Input:** `readings = [-7, 2, 5, -3, 1, 2, 6, -4]`
- **Output:** `[[-7, 1, 6], [-7, 2, 5], [-4, 2, 2], [-3, 1, 2]]`
- **Explanation:** All four distinct combinations sum to `0` with no duplicate triplets.

### Example 2
- **Input:** `readings = [-5, -2, 3, 8]`
- **Output:** `[]`
- **Explanation:** No three values add up to `0`.

### Example 3
- **Input:** `readings = [0, 0, 0, 0]`
- **Output:** `[[0, 0, 0]]`
- **Explanation:** Duplicate zeros produce only one unique triplet.

## Approach

Use **sorting + anchor iteration + two pointers**:
1. Sort `readings` ascending.
2. For each `anchor` index:
   - Stop early if `readings[anchor] > 0` (no later values can bring the sum back to `0`).
   - Skip duplicate anchor values.
3. Sweep `left` and `right` pointers inward on the suffix, using `long` arithmetic for overflow safety.
4. When a zero sum is found, record the triplet and skip duplicate `left` / `right` values.

## Complexity

- **Time Complexity:** `O(n^2)`
- **Space Complexity:** `O(1)` auxiliary (excluding output list and sort stack)
