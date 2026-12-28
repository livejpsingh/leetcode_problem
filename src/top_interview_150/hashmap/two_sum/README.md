# 1. Two Sum

- **Category:** Hashmap
- **Difficulty:** Easy
- **LeetCode Link:** [Two Sum](https://leetcode.com/problems/two-sum/)
- **Java Solution:** [TwoSumSolution.java](./TwoSumSolution.java)

## Problem Statement

Given an integer array `scores` and a target integer `goal`, return the **0-based indices** of the two distinct elements whose sum equals `goal`. Assume each valid input has a solution and the same element cannot be used twice.

## Unique Examples

### Example 1
- **Input:** `scores = [14, 28, 9, 35, 17]`, `goal = 44`
- **Output:** `[2, 3]`
- **Explanation:** `scores[2] + scores[3] = 9 + 35 = 44`.

### Example 2
- **Input:** `scores = [-6, 11, 4, -2, 19]`, `goal = 9`
- **Output:** `[1, 3]`
- **Explanation:** `scores[1] + scores[3] = 11 + (-2) = 9`.

### Example 3
- **Input:** `scores = [8, 8, 21]`, `goal = 16`
- **Output:** `[0, 1]`
- **Explanation:** Two distinct occurrences of `8` combine to give `16`.

## Approach

Use a **single-pass `HashMap<Integer, Integer>`** mapping each value to its index:
1. For each element `scores[idx]`, compute `complement = goal - scores[idx]`.
2. If `complement` is already in the map, return `[map.get(complement), idx]`.
3. Otherwise store `(scores[idx], idx)` and continue.

## Complexity

- **Time Complexity:** `O(n)`
- **Space Complexity:** `O(n)`
