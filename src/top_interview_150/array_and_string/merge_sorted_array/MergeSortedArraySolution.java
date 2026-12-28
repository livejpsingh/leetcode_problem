package top_interview_150.array_and_string.merge_sorted_array;

import java.util.Arrays;

/**
 * LeetCode 88: Merge Sorted Array
 *
 * Unique In-Place Approach:
 * Fill the destination array from the back using three pointers so existing
 * elements in the front segment are never overwritten before being compared.
 *
 * Time Complexity:  O(m + n)
 * Space Complexity: O(1)
 */
public class MergeSortedArraySolution {

    public void mergeInPlace(int[] destination, int destCount, int[] incoming, int incomingCount) {
        int destTail = destCount - 1;
        int incomingTail = incomingCount - 1;
        int writeCursor = destCount + incomingCount - 1;

        while (incomingTail >= 0) {
            if (destTail >= 0 && destination[destTail] > incoming[incomingTail]) {
                destination[writeCursor--] = destination[destTail--];
            } else {
                destination[writeCursor--] = incoming[incomingTail--];
            }
        }
    }

    public static void main(String[] args) {
        MergeSortedArraySolution solver = new MergeSortedArraySolution();

        int[] case1Dest = {4, 9, 15, 0, 0, 0, 0};
        int[] case1Incoming = {2, 7, 15, 22};
        solver.mergeInPlace(case1Dest, 3, case1Incoming, 4);
        System.out.println("Example 1: " + Arrays.toString(case1Dest));

        int[] case2Dest = {42};
        int[] case2Incoming = {};
        solver.mergeInPlace(case2Dest, 1, case2Incoming, 0);
        System.out.println("Example 2: " + Arrays.toString(case2Dest));

        int[] case3Dest = {0, 0};
        int[] case3Incoming = {-5, 8};
        solver.mergeInPlace(case3Dest, 0, case3Incoming, 2);
        System.out.println("Example 3: " + Arrays.toString(case3Dest));
    }
}
