/*
Problem: Remove Duplicates from Sorted Array
--------------------------------------------
Given an integer array `nums` sorted in non-decreasing order, remove the duplicates in-place 
such that each unique element appears only once. The relative order of the elements should be kept the same. 
Return the number of unique elements in `nums`. Modify the array in-place.

There are two approaches provided here:
1. Using a Set (not optimal, but easy to understand).
2. Using Two Pointers (optimal, O(n)).

-------------------------------------------------
Time Complexity Analysis:
-------------------------------------------------
1. removeDuplicates_set:
   - Iterates through all elements once: O(n).
   - Inserts into a LinkedHashSet (insertion: O(1) average per element).
   - Copies set back into array: O(n).
   => Overall: O(n).

2. removeDuplicates (Two Pointer Approach):
   - Uses a single pass with two pointers.
   - Each element is visited once, and comparison is O(1).
   => Overall: O(n).

-------------------------------------------------
Space Complexity Analysis:
-------------------------------------------------
1. removeDuplicates_set:
   - Uses a LinkedHashSet to store unique elements.
   - In the worst case, all n elements are unique.
   => O(n) extra space.

2. removeDuplicates (Two Pointer Approach):
   - Operates in-place with only a few integer variables.
   => O(1) extra space.

-------------------------------------------------
*/

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();

        // ===== Test Cases =====
        // Change values here to test different scenarios
        int[][] testCases = {
            {1, 1, 2},             // Standard case: duplicates present
            {0, 0, 1, 1, 1, 2, 2, 3, 3, 4}, // Multiple duplicates
            {1, 2, 3, 4, 5},       // Already unique
            {1, 1, 1, 1, 1},       // All elements equal
            {10},                  // Single element
            {},                    // Empty array
            {1, 2, 2, 3, 3, 3, 4}, // Mixed duplicates
            {5, 5, 6, 6, 7, 7, 8, 9}, // Pairs of duplicates
        };

        for (int i = 0; i < testCases.length; i++) {
            int[] nums = Arrays.copyOf(testCases[i], testCases[i].length); // copy for fair testing

            System.out.println("-------------------------------------------------");
            System.out.println("Test Case " + (i + 1) + ": Input = " + Arrays.toString(testCases[i]));

            // Using two-pointer approach
            int len1 = sol.removeDuplicates(nums);
            System.out.println("Two Pointer Result: length = " + len1 + ", array = " + Arrays.toString(Arrays.copyOf(nums, len1)));

            // Reset nums for set-based test
            nums = Arrays.copyOf(testCases[i], testCases[i].length);
            int len2 = sol.removeDuplicates_set(nums);
            System.out.println("Set-based Result:   length = " + len2 + ", array = " + Arrays.toString(Arrays.copyOf(nums, len2)));
        }
    }
}

class Solution {
    // Approach 1: Using LinkedHashSet (preserves order, but not optimal)
    public int removeDuplicates_set(int[] nums) {
        Set<Integer> set = new LinkedHashSet<>();
        for (int num : nums) {
            set.add(num);
        }

        int i = 0;
        for (int val : set) {
            nums[i++] = val;
        }

        return i;
    }

    // Approach 2: Optimal - Two Pointer technique
    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;

        int slow = 1; // Position to place the next unique element
        for (int fast = 1; fast < nums.length; fast++) {
            if (nums[fast] != nums[fast - 1]) {
                nums[slow++] = nums[fast];
            }
        }
        return slow;
    }
}
