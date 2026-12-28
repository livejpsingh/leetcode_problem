# 27. Remove Element

- **Category:** Array / String
- **Difficulty:** Easy
- **LeetCode Link:** [Remove Element](https://leetcode.com/problems/remove-element/)
- **Java Solution:** [RemoveElementSolution.java](./RemoveElementSolution.java)

## Problem Statement

Given an integer array `values` and an integer `excludedValue`, remove all occurrences of `excludedValue` **in-place**. Return the count `k` of elements that remain, placed in the first `k` slots of `values`.

## Unique Examples

### Example 1
- **Input:** `values = [12, 7, 19, 7, 3, 7, 25]`, `excludedValue = 7`
- **Output:** `count = 4`, `prefix = [12, 19, 3, 25]`
- **Explanation:** All three occurrences of `7` are removed while preserving the relative order of the remaining items.

### Example 2
- **Input:** `values = [5, 5, 5]`, `excludedValue = 5`
- **Output:** `count = 0`, `prefix = []`
- **Explanation:** Every element matches `excludedValue`.

### Example 3
- **Input:** `values = [10, 20, 30]`, `excludedValue = 99`
- **Output:** `count = 3`, `prefix = [10, 20, 30]`
- **Explanation:** `99` is absent, so all elements stay intact.

## Approach

Use a **read/write two-pointer compaction**:
1. Iterate `readPos` through `values`.
2. Whenever `values[readPos] != excludedValue`, copy it to `values[writePos]` and advance `writePos`.
3. Return `writePos` as the new logical length.

> **Alternative Note:** If order does not matter and removals are rare, swapping matching elements with the tail element reduces array writes.

## Complexity

- **Time Complexity:** `O(n)`
- **Space Complexity:** `O(1)`
