package top_interview_150.two_pointers.three_sum;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode 15: 3Sum
 *
 * Unique Sort + Converging Two-Pointer Approach:
 * Sort the readings first, then anchor each distinct value and sweep the
 * remaining subarray from both ends to collect unique zero-sum triplets.
 * Stops early once the anchor value becomes positive.
 *
 * Time Complexity:  O(n^2)
 * Space Complexity: O(1) auxiliary (excluding output list)
 */
public class ThreeSumSolution {

    public List<List<Integer>> collectZeroTriplets(int[] readings) {
        List<List<Integer>> triplets = new ArrayList<>();
        if (readings == null || readings.length < 3) {
            return triplets;
        }

        Arrays.sort(readings);

        for (int anchor = 0; anchor < readings.length - 2; anchor++) {
            // Sorted array cannot form a zero sum starting with a positive number
            if (readings[anchor] > 0) {
                break;
            }
            // Skip repeated anchor values to guarantee unique triplets
            if (anchor > 0 && readings[anchor] == readings[anchor - 1]) {
                continue;
            }

            int left = anchor + 1;
            int right = readings.length - 1;

            while (left < right) {
                long total = (long) readings[anchor] + readings[left] + readings[right];
                if (total == 0) {
                    triplets.add(Arrays.asList(readings[anchor], readings[left], readings[right]));
                    left++;
                    right--;
                    while (left < right && readings[left] == readings[left - 1]) {
                        left++;
                    }
                    while (left < right && readings[right] == readings[right + 1]) {
                        right--;
                    }
                } else if (total < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return triplets;
    }

    public static void main(String[] args) {
        ThreeSumSolution solver = new ThreeSumSolution();

        int[] sample1 = {-7, 2, 5, -3, 1, 2, 6, -4};
        System.out.println("Example 1: " + solver.collectZeroTriplets(sample1));

        int[] sample2 = {-5, -2, 3, 8};
        System.out.println("Example 2: " + solver.collectZeroTriplets(sample2));

        int[] sample3 = {0, 0, 0, 0};
        System.out.println("Example 3: " + solver.collectZeroTriplets(sample3));
    }
}
