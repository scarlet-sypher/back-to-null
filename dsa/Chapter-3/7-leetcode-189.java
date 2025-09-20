/*
Problem: Rotate Array
--------------------------------------------
Given an integer array `nums`, rotate the array to the right by `k` steps, 
where `k` is non-negative.

Two solutions are provided:
1. Using extra space (copy last k elements, shift the rest).
2. Optimal in-place solution using reversal.

-------------------------------------------------
Time Complexity Analysis:
-------------------------------------------------
1. rotate_extraSpace:
   - Copy last k elements: O(k).
   - Shift remaining elements: O(n - k).
   - Copy temp back: O(k).
   => Overall: O(n).

2. rotate (Reversal Algorithm):
   - Reverse entire array: O(n).
   - Reverse first k elements: O(k).
   - Reverse last n-k elements: O(n-k).
   => Overall: O(n).

-------------------------------------------------
Space Complexity Analysis:
-------------------------------------------------
1. rotate_extraSpace:
   - Uses an extra array of size k.
   => O(k) space.

2. rotate (Reversal Algorithm):
   - Operates fully in-place.
   => O(1) extra space.

-------------------------------------------------
*/

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();

        // ===== Test Cases =====
        // Change values here to test different scenarios
        int[] nums1 = {1, 2, 3, 4, 5, 6, 7}; // Example: rotated by 3 → [5,6,7,1,2,3,4]
        int k1 = 3;

        int[] nums2 = {-1, -100, 3, 99}; // Example: rotated by 2 → [3,99,-1,-100]
        int k2 = 2;

        int[] nums3 = {1, 2, 3}; // Small array, rotated by 4 (k > n case)
        int k3 = 4;

        int[] nums4 = {1, 1, 1, 1}; // All elements equal
        int k4 = 2;

        int[] nums5 = {10}; // Single element
        int k5 = 7;

        int[] nums6 = {}; // Empty array
        int k6 = 3;

        // Running both methods for each test case
        runTestCase(sol, nums1, k1, 1);
        runTestCase(sol, nums2, k2, 2);
        runTestCase(sol, nums3, k3, 3);
        runTestCase(sol, nums4, k4, 4);
        runTestCase(sol, nums5, k5, 5);
        runTestCase(sol, nums6, k6, 6);
    }

    private static void runTestCase(Solution sol, int[] nums, int k, int testNum) {
        System.out.println("-------------------------------------------------");
        System.out.println("Test " + testNum + ": Input = " + Arrays.toString(nums) + ", k = " + k);

        // Extra space approach
        int[] copy1 = Arrays.copyOf(nums, nums.length);
        if (copy1.length > 0) {
            sol.rotate_extraSpace(copy1, k);
            System.out.println("ExtraSpace Rotation: " + Arrays.toString(copy1));
        } else {
            System.out.println("ExtraSpace Rotation: [] (empty array)");
        }

        // In-place reversal approach
        int[] copy2 = Arrays.copyOf(nums, nums.length);
        if (copy2.length > 0) {
            sol.rotate(copy2, k);
            System.out.println("Reversal Rotation:   " + Arrays.toString(copy2));
        } else {
            System.out.println("Reversal Rotation:   [] (empty array)");
        }
    }
}

class Solution {
    // Approach 1: Using extra space
    public void rotate_extraSpace(int[] nums, int k) {
        k = k % nums.length;
        int[] temp = new int[k];
        for (int i = 0; i < k; i++) temp[i] = nums[nums.length - k + i];

        for (int i = nums.length - k - 1; i >= 0; i--) nums[i + k] = nums[i];

        for (int i = 0; i < k; i++) nums[i] = temp[i];
    }

    // Helper for reversal
    void reverse(int[] nums, int left, int right) {
        while (left < right) {
            int temp = nums[left];
            nums[left++] = nums[right];
            nums[right--] = temp;
        }
    }

    // Approach 2: In-place using reversal
    public void rotate(int[] nums, int k) {
        k = k % nums.length;
        reverse(nums, 0, nums.length - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, nums.length - 1);
    }
}
