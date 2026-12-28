package top_interview_150.array_and_string.remove_element;

import java.util.Arrays;

/**
 * LeetCode 27: Remove Element
 *
 * Unique In-Place Approach:
 * Maintain a write index for values that do not match the excluded value.
 * This preserves the relative order of all kept items in a single pass.
 *
 * Time Complexity:  O(n)
 * Space Complexity: O(1)
 */
public class RemoveElementSolution {

    public int compactWithoutValue(int[] values, int excludedValue) {
        int writePos = 0;
        for (int readPos = 0; readPos < values.length; readPos++) {
            if (values[readPos] != excludedValue) {
                values[writePos++] = values[readPos];
            }
        }
        return writePos;
    }

    public static void main(String[] args) {
        RemoveElementSolution solver = new RemoveElementSolution();

        int[] sample1 = {12, 7, 19, 7, 3, 7, 25};
        int kept1 = solver.compactWithoutValue(sample1, 7);
        System.out.println("Example 1: count=" + kept1 + ", prefix=" + Arrays.toString(Arrays.copyOf(sample1, kept1)));

        int[] sample2 = {5, 5, 5};
        int kept2 = solver.compactWithoutValue(sample2, 5);
        System.out.println("Example 2: count=" + kept2 + ", prefix=" + Arrays.toString(Arrays.copyOf(sample2, kept2)));

        int[] sample3 = {10, 20, 30};
        int kept3 = solver.compactWithoutValue(sample3, 99);
        System.out.println("Example 3: count=" + kept3 + ", prefix=" + Arrays.toString(Arrays.copyOf(sample3, kept3)));
    }
}
