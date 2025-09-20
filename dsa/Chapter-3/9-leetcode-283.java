/*
Problem: Move Zeroes
--------------------------------------------
Given an integer array `nums`, move all 0's to the end of it while maintaining 
the relative order of the non-zero elements. Do this in-place without making a copy 
of the array if possible.

Two approaches are provided:
1. Using an extra array (simpler but not optimal).
2. Optimal in-place solution using Two Pointers.

-------------------------------------------------
Time Complexity Analysis:
-------------------------------------------------
1. moveZeroes (Extra Array):
   - Iterates through nums once to copy non-zero elements: O(n).
   - Iterates again to overwrite nums with temp: O(n).
   => Overall: O(n).

2. moveZeroes_optimal (Two Pointers):
   - Single pass through the array (fast pointer traverses each element once).
   - Swapping occurs at most n times.
   => Overall: O(n).

-------------------------------------------------
Space Complexity Analysis:
-------------------------------------------------
1. moveZeroes (Extra Array):
   - Uses an auxiliary array of size n.
   => O(n) space.

2. moveZeroes_optimal (Two Pointers):
   - Operates in-place with only a few integer variables.
   => O(1) extra space.

-------------------------------------------------
*/

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();

        // ===== Test Cases =====
        // Change values here to test different scenarios
        int[] nums1 = {0, 1, 0, 3, 12};     // Standard example → [1,3,12,0,0]
        int[] nums2 = {0, 0, 0, 1};         // Multiple zeros at front
        int[] nums3 = {1, 2, 3};            // No zeros
        int[] nums4 = {0, 0, 0};            // All zeros
        int[] nums5 = {10};                 // Single element (non-zero)
        int[] nums6 = {0};                  // Single element (zero)
        int[] nums7 = {};                   // Empty array
        int[] nums8 = {4, 0, 5, 0, 6, 0};   // Alternating zeros

        runTestCase(sol, nums1, 1);
        runTestCase(sol, nums2, 2);
        runTestCase(sol, nums3, 3);
        runTestCase(sol, nums4, 4);
        runTestCase(sol, nums5, 5);
        runTestCase(sol, nums6, 6);
        runTestCase(sol, nums7, 7);
        runTestCase(sol, nums8, 8);
    }

    private static void runTestCase(Solution sol, int[] nums, int testNum) {
        System.out.println("-------------------------------------------------");
        System.out.println("Test " + testNum + ": Input = " + Arrays.toString(nums));

        // Extra space approach
        int[] copy1 = Arrays.copyOf(nums, nums.length);
        sol.moveZeroes(copy1);
        System.out.println("ExtraSpace Result:  " + Arrays.toString(copy1));

        // Optimal in-place approach
        int[] copy2 = Arrays.copyOf(nums, nums.length);
        sol.moveZeroes_optimal(copy2);
        System.out.println("Optimal Result:     " + Arrays.toString(copy2));
    }
}

class Solution {
    // Approach 1: Using Extra Array
    public void moveZeroes(int[] nums) {
        int[] temp = new int[nums.length];
        int j = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) temp[j++] = nums[i];
        }

        for (int i = 0; i < nums.length; i++) {
            nums[i] = temp[i];
        }
    }

    // Approach 2: Optimal - In-place using Two Pointers
    public void moveZeroes_optimal(int[] nums) {
        int slow = 0;
        for (int fast = 0; fast < nums.length; fast++) {
            if (nums[fast] != 0) {
                int temp = nums[slow];
                nums[slow] = nums[fast];
                nums[fast] = temp;
                slow++;
            }
        }
    }
}
