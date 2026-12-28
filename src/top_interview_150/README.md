# LeetCode Top Interview 150 (Java)

Unique, fully working Java implementations and documentation inspired by the structure of [hiteshmahto/Leetcode-Top-Interview-150](https://github.com/hiteshmahto/Leetcode-Top-Interview-150).

All problem descriptions, variable names, code implementations, and test examples use **unique custom values and explanations** distinct from the source repository (where the starter files were incomplete or empty).

## Implemented Problems

| # | Problem | Category | Difficulty | Solution | Complexity (Time / Space) |
|---|---|---|---|---|---|
| 88 | Merge Sorted Array | Array / String | Easy | [MergeSortedArraySolution.java](./array_and_string/merge_sorted_array/MergeSortedArraySolution.java) | `O(m + n)` / `O(1)` |
| 27 | Remove Element | Array / String | Easy | [RemoveElementSolution.java](./array_and_string/remove_element/RemoveElementSolution.java) | `O(n)` / `O(1)` |
| 1 | Two Sum | Hashmap | Easy | [TwoSumSolution.java](./hashmap/two_sum/TwoSumSolution.java) | `O(n)` / `O(n)` |
| 167 | Two Sum II - Input Array Is Sorted | Two Pointers | Medium | [TwoSumIISortedSolution.java](./two_pointers/two_sum_ii_sorted/TwoSumIISortedSolution.java) | `O(n)` / `O(1)` |
| 15 | 3Sum | Two Pointers | Medium | [ThreeSumSolution.java](./two_pointers/three_sum/ThreeSumSolution.java) | `O(n^2)` / `O(1)` |

## Topic Folders

- `array_and_string/` — In-place array manipulation and string problems
- `hashmap/` — Lookup-based problems using hash tables
- `two_pointers/` — Converging and fast/slow pointer techniques

## Compile & Run

From the repository root:

```bash
javac -d out src/top_interview_150/array_and_string/merge_sorted_array/MergeSortedArraySolution.java \
  src/top_interview_150/array_and_string/remove_element/RemoveElementSolution.java \
  src/top_interview_150/hashmap/two_sum/TwoSumSolution.java \
  src/top_interview_150/two_pointers/two_sum_ii_sorted/TwoSumIISortedSolution.java \
  src/top_interview_150/two_pointers/three_sum/ThreeSumSolution.java
```

Then run any class, for example:

```bash
java -cp out top_interview_150.two_pointers.three_sum.ThreeSumSolution
```
