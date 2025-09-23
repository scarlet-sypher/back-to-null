/*
Problem: Squares of a Sorted Array (LeetCode 977)

Given an integer array nums sorted in non-decreasing order, 
return an array of the squares of each number sorted in non-decreasing order.

Example:
Input:  nums = [-4,-1,0,3,10]
Output: [0,1,9,16,100]

-----------------------------------------------------
Time Complexity Analysis:
1. Using Arrays.sort (sortedSquares_usingInBuildSort):
   - Step 1: Traverse the array once to square each element → O(n).
   - Step 2: Use Arrays.sort() → O(n log n).
   - Total: O(n log n).

2. Using Two Pointers (sortedSquares):
   - Since the input array is already sorted:
     • Negative numbers at the left may become large positive squares.
     • Positive numbers at the right are already non-decreasing.
   - Use two pointers (left and right) to compare absolute values and fill the result array from end to start.
   - Each element is processed exactly once.
   - Total: O(n).

-----------------------------------------------------
Space Complexity Analysis:
1. Using Arrays.sort:
   - O(1) extra space (in-place squaring) + sorting (depends on implementation, 
     but typically O(log n) recursion stack for quicksort/mergesort).
   - Total: O(log n).

2. Using Two Pointers:
   - Extra array `result` of size n.
   - Only a few variables besides that.
   - Total: O(n).
-----------------------------------------------------
*/

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();

        // ===== Test Cases =====
        // Change values here to test different scenarios

        int[] nums1 = {-4, -1, 0, 3, 10};   // Mixed negatives & positives
        int[] nums2 = {-7, -3, 2, 3, 11};   // Negative + positive mix
        int[] nums3 = {0};                  // Single element
        int[] nums4 = {1, 2, 3, 4};         // Already sorted ascending
        int[] nums5 = {-4, -3, -2, -1};     // All negative numbers
        int[] nums6 = {5, 5, 5, 5};         // All equal
        int[] nums7 = {};                   // Empty array (edge case)

        // ===== Running Test Cases =====
        runTestCase(sol, nums1, 1);
        runTestCase(sol, nums2, 2);
        runTestCase(sol, nums3, 3);
        runTestCase(sol, nums4, 4);
        runTestCase(sol, nums5, 5);
        runTestCase(sol, nums6, 6);
        runTestCase(sol, nums7, 7);
    }

    // Helper method to format and run each test
    private static void runTestCase(Solution sol, int[] nums, int testCaseNum) {
        System.out.println("-------------------------------------------------");
        System.out.print("Test " + testCaseNum + " Input:  ");
        printArray(nums);

        // Brute-force using Arrays.sort
        int[] bruteForceResult = sol.sortedSquares_usingInBuildSort(Arrays.copyOf(nums, nums.length));
        System.out.print("Brute Force Result: ");
        printArray(bruteForceResult);

        // Optimized using Two Pointers
        int[] optimizedResult = sol.sortedSquares(Arrays.copyOf(nums, nums.length));
        System.out.print("Two Pointer Result: ");
        printArray(optimizedResult);
    }

    // Utility function to print arrays
    private static void printArray(int[] arr) {
        if (arr == null || arr.length == 0) {
            System.out.println("[] (empty array)");
            return;
        }
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }
}

class Solution {
    // Method 1: Square elements + use Arrays.sort
    public int[] sortedSquares_usingInBuildSort(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            nums[i] = nums[i] * nums[i];
        }
        Arrays.sort(nums);
        return nums;
    }

    // Method 2: Two Pointers (Optimized)
    public int[] sortedSquares(int[] nums) {
        int[] result = new int[nums.length];
        int left = 0, right = nums.length - 1, pos = nums.length - 1;

        while (left <= right) {
            int leftSquare = nums[left] * nums[left];
            int rightSquare = nums[right] * nums[right];

            if (leftSquare > rightSquare) {
                result[pos--] = leftSquare;
                left++;
            } else {
                result[pos--] = rightSquare;
                right--;
            }
        }
        return result;
    }
}
