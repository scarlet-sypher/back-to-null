/*
Problem: Max Consecutive Ones
---------------------------------
Given a binary array nums (only containing 0s and 1s), 
return the maximum number of consecutive 1's in the array.

Example:
Input: nums = [1,1,0,1,1,1]
Output: 3

Explanation:
The first two 1's form a sequence, but then a 0 breaks it. 
The longest sequence of 1's is of length 3.

---------------------------------
Time Complexity Analysis:
- We loop through all elements of nums once.
- For each element:
  - If it is 1 → increase count, update max.
  - If it is 0 → reset count.
- Each check/update is O(1).
- Total = O(n), where n = length of nums.

---------------------------------
Space Complexity Analysis:
- We only use two integer variables (max and count).
- No extra data structures.
- Overall: O(1).
*/

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();

        // ===== Test Cases =====
        // Change values here to test different scenarios
        int[] nums1 = {1, 1, 0, 1, 1, 1};  // Example from LeetCode → Output: 3
        int[] nums2 = {1, 0, 1, 1, 0, 1};  // Multiple streaks, longest = 2
        int[] nums3 = {0, 0, 0};           // All zeros → Output: 0
        int[] nums4 = {1, 1, 1, 1};        // All ones → Output: 4
        int[] nums5 = {1};                 // Single element (1) → Output: 1
        int[] nums6 = {0};                 // Single element (0) → Output: 0
        int[] nums7 = {};                  // Empty array → Output: 0
        int[] nums8 = {0,1,0,1,1,0,1,1,1}; // Longest streak at end → Output: 3
        int[] nums9 = {1,0,0,0,0,1};       // Two single 1's separated → Output: 1

        // ===== Running all test cases =====
        runTestCase(sol, nums1, "Test 1");
        runTestCase(sol, nums2, "Test 2");
        runTestCase(sol, nums3, "Test 3");
        runTestCase(sol, nums4, "Test 4");
        runTestCase(sol, nums5, "Test 5");
        runTestCase(sol, nums6, "Test 6");
        runTestCase(sol, nums7, "Test 7");
        runTestCase(sol, nums8, "Test 8");
        runTestCase(sol, nums9, "Test 9");
    }

    private static void runTestCase(Solution sol, int[] nums, String label) {
        System.out.println("-------------------------------------------------");
        System.out.println(label + " Input: " + Arrays.toString(nums));
        int result = sol.findMaxConsecutiveOnes(nums);
        System.out.println(label + " Output: " + result);
    }
}

class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max = 0, count = 0;

        for (int num : nums) {
            if (num == 1) {
                count += 1;
                max = Math.max(count, max);
            } else {
                count = 0;
            }
        }

        return max;
    }
}
