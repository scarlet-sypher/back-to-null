/*
Problem: Sort Colors (LeetCode 75)
-----------------------------------
Given an array nums with n objects colored red, white, or blue, 
sort them in-place so that objects of the same color are adjacent, 
with the colors in the order red (0), white (1), and blue (2).

You must solve this problem without using the library's sort function.

Approaches implemented:
1. Brute Force (using Arrays.sort)
2. Counting sort approach
3. Dutch National Flag Algorithm (Optimal)

-------------------------------------------------
Time Complexity Analysis:
1. Brute Force:
   - Arrays.sort() uses Dual-Pivot QuickSort (average O(n log n)).
   - Worst-case: O(n log n), Best-case: O(n).
2. Counting Sort (better):
   - First pass: O(n) to count occurrences of 0, 1, 2.
   - Second pass: O(n) to overwrite values in sorted order.
   - Total: O(n).
3. Dutch National Flag Algorithm (Optimal):
   - Single pass through array with three pointers (low, mid, high).
   - Each element is checked at most once, and swaps take O(1).
   - Total: O(n).

-------------------------------------------------
Space Complexity:
1. Brute Force:
   - O(1) extra (in-place, though Arrays.sort may use small helper memory).
2. Counting Sort:
   - O(1) extra (only counters for 0,1,2).
3. Dutch National Flag:
   - O(1) extra (just three pointers).
*/

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // ===== Test Cases =====
        // Change values here to test different scenarios
        int[] nums1 = {2, 0, 2, 1, 1, 0};  // mixed colors
        int[] nums2 = {0, 1, 2};           // already sorted ascending
        int[] nums3 = {2, 2, 2};           // all same color
        int[] nums4 = {2, 1, 0};           // sorted descending
        int[] nums5 = {0};                 // single element
        int[] nums6 = {};                  // empty array
        int[] nums7 = {1, 0, 1, 0, 2, 2};  // mixed pattern

        Solution sol = new Solution();

        // Run and print results for each test case
        runTest("Test 1", nums1.clone(), sol);
        runTest("Test 2", nums2.clone(), sol);
        runTest("Test 3", nums3.clone(), sol);
        runTest("Test 4", nums4.clone(), sol);
        runTest("Test 5", nums5.clone(), sol);
        runTest("Test 6", nums6.clone(), sol);
        runTest("Test 7", nums7.clone(), sol);
    }

    private static void runTest(String testName, int[] nums, Solution sol) {
        System.out.println("-------------------------------------------------");
        System.out.println(testName);
        System.out.println("Input : " + Arrays.toString(nums));
        sol.sortColors(nums); // Using optimal Dutch National Flag algorithm
        System.out.println("Output: " + Arrays.toString(nums));
    }
}

class Solution {
    public void sortColors_bruteForce(int[] nums) {
        Arrays.sort(nums);
    }

    public void sortColors_better(int[] nums) {
        int red = 0, white = 0, blue = 0;

        for (int num : nums) {
            if (num == 0) red++;
            else if (num == 1) white++;
            else blue++;
        }

        for (int i = 0; i < nums.length; i++) {
            if (red != 0) {
                nums[i] = 0;
                red--;
            } else if (white != 0) {
                nums[i] = 1;
                white--;
            } else {
                nums[i] = 2;
                blue--;
            }
        }
    }

    public void sortColors(int[] nums) {
        int low = 0, mid = 0, high = nums.length - 1;

        while (mid <= high) {
            if (nums[mid] == 0) {
                int temp = nums[low];
                nums[low] = nums[mid];
                nums[mid] = temp;
                low++;
                mid++;
            } else if (nums[mid] == 1) {
                mid++;
            } else {
                int temp = nums[mid];
                nums[mid] = nums[high];
                nums[high] = temp;
                high--;
            }
        }
    }
}

