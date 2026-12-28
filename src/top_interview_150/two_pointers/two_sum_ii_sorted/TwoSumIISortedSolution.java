package top_interview_150.two_pointers.two_sum_ii_sorted;

import java.util.Arrays;

/**
 * LeetCode 167: Two Sum II - Input Array Is Sorted
 *
 * Unique Two-Pointer Approach:
 * Place pointers at opposite ends of the sorted sequence and narrow the window
 * based on whether the current sum is smaller or larger than the desired total.
 * Returns 1-based indices as required by the problem contract.
 *
 * Time Complexity:  O(n)
 * Space Complexity: O(1)
 */
public class TwoSumIISortedSolution {

    public int[] findOneBasedPair(int[] sortedValues, int targetTotal) {
        int leftIdx = 0;
        int rightIdx = sortedValues.length - 1;

        while (leftIdx < rightIdx) {
            long currentSum = (long) sortedValues[leftIdx] + sortedValues[rightIdx];
            if (currentSum == targetTotal) {
                return new int[]{leftIdx + 1, rightIdx + 1};
            } else if (currentSum < targetTotal) {
                leftIdx++;
            } else {
                rightIdx--;
            }
        }
        throw new IllegalArgumentException("No valid pair found for target: " + targetTotal);
    }

    public static void main(String[] args) {
        TwoSumIISortedSolution solver = new TwoSumIISortedSolution();

        int[] sample1 = {3, 8, 12, 19, 27, 34};
        System.out.println("Example 1: " + Arrays.toString(solver.findOneBasedPair(sample1, 31)));

        int[] sample2 = {-15, -4, 0, 5, 9, 20};
        System.out.println("Example 2: " + Arrays.toString(solver.findOneBasedPair(sample2, 5)));

        int[] sample3 = {6, 6, 14, 22};
        System.out.println("Example 3: " + Arrays.toString(solver.findOneBasedPair(sample3, 12)));
    }
}
