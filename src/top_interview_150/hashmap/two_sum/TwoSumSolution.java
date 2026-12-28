package top_interview_150.hashmap.two_sum;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 1: Two Sum
 *
 * Unique Single-Pass HashMap Approach:
 * Record each visited value and its position in a lookup map. Before storing
 * the current item, check whether its required complement has already appeared.
 *
 * Time Complexity:  O(n)
 * Space Complexity: O(n)
 */
public class TwoSumSolution {

    public int[] locatePairIndices(int[] scores, int goal) {
        Map<Integer, Integer> indexByValue = new HashMap<>();
        for (int idx = 0; idx < scores.length; idx++) {
            int complement = goal - scores[idx];
            if (indexByValue.containsKey(complement)) {
                return new int[]{indexByValue.get(complement), idx};
            }
            indexByValue.put(scores[idx], idx);
        }
        throw new IllegalArgumentException("No pair sums to target: " + goal);
    }

    public static void main(String[] args) {
        TwoSumSolution solver = new TwoSumSolution();

        int[] sample1 = {14, 28, 9, 35, 17};
        System.out.println("Example 1: " + Arrays.toString(solver.locatePairIndices(sample1, 44)));

        int[] sample2 = {-6, 11, 4, -2, 19};
        System.out.println("Example 2: " + Arrays.toString(solver.locatePairIndices(sample2, 9)));

        int[] sample3 = {8, 8, 21};
        System.out.println("Example 3: " + Arrays.toString(solver.locatePairIndices(sample3, 16)));
    }
}
