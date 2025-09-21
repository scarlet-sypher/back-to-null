/*
Problem: Missing Number
---------------------------------
Given an array nums containing n distinct numbers in the range [0, n],
return the only number in the range that is missing from the array.

Example:
Input: nums = [3,0,1]
Output: 2

---------------------------------
Time Complexity Analysis:
1. XOR Approach (missingNumber):
   - First loop runs from 0 to n → O(n).
   - Second loop runs over all nums → O(n).
   - Total time = O(n + n) = O(n).
   - Each XOR operation takes O(1).
   - Overall: O(n).

2. Sum of Natural Numbers Approach (missingNumber_sumOfNatualNumber):
   - Single pass to compute sum of elements → O(n).
   - Simple arithmetic for natural sum → O(1).
   - Overall: O(n).

3. Sorting Approach (missingNumber_sorting):
   - Sorting takes O(n log n).
   - One pass to check indices → O(n).
   - Overall: O(n log n).

---------------------------------
Space Complexity Analysis:
1. XOR Approach:
   - Only uses an integer variable (xor) → O(1).

2. Sum of Natural Numbers Approach:
   - Uses integer variables (sum, n, natural) → O(1).

3. Sorting Approach:
   - Sorting in Java (Arrays.sort) requires O(log n) stack space.
   - Overall: O(log n).

---------------------------------
Best Approach:
- XOR or Sum of Natural Numbers → O(n) time, O(1) space.
- Sorting is less optimal here.
*/

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();

        // ===== Test Cases =====
        // Change values here to test different scenarios
        int[] nums1 = {3, 0, 1};              // Missing number = 2
        int[] nums2 = {0, 1};                 // Missing number = 2
        int[] nums3 = {9,6,4,2,3,5,7,0,1};    // Missing number = 8
        int[] nums4 = {0};                    // Single element, missing = 1
        int[] nums5 = {1};                    // Single element, missing = 0
        int[] nums6 = {};                     // Empty array, missing = 0
        int[] nums7 = {0,1,2,3,4};            // No missing, should return 5
        int[] nums8 = {5,4,3,2,1};            // Reverse order, missing = 0

        // ===== Running all methods on each test case =====
        runTestCase(sol, nums1, "Test 1");
        runTestCase(sol, nums2, "Test 2");
        runTestCase(sol, nums3, "Test 3");
        runTestCase(sol, nums4, "Test 4");
        runTestCase(sol, nums5, "Test 5");
        runTestCase(sol, nums6, "Test 6");
        runTestCase(sol, nums7, "Test 7");
        runTestCase(sol, nums8, "Test 8");
    }

    private static void runTestCase(Solution sol, int[] nums, String label) {
        System.out.println("-------------------------------------------------");
        System.out.println(label + " Input: " + Arrays.toString(nums));

        int ans1 = sol.missingNumber(nums.clone()); // XOR
        int ans2 = sol.missingNumber_sumOfNatualNumber(nums.clone()); // Sum
        int ans3 = sol.missingNumber_sorting(nums.clone()); // Sorting

        System.out.println(label + " Output (XOR): " + ans1);
        System.out.println(label + " Output (Sum of Natural Numbers): " + ans2);
        System.out.println(label + " Output (Sorting): " + ans3);
    }
}

class Solution {
    // XOR approach
    public int missingNumber(int[] nums) {
        int xor = 0;
        for (int i = 0; i <= nums.length; i++) {
            xor ^= i;
        }
        for (int num : nums) {
            xor ^= num;
        }
        return xor;
    }

    // Sum of natural numbers approach
    public int missingNumber_sumOfNatualNumber(int[] nums) {
        int sum = 0;
        for (int num : nums) sum += num;

        int n = nums.length;
        int natural = (n * (n + 1)) / 2;

        return natural - sum;
    }

    // Sorting approach
    public int missingNumber_sorting(int[] nums) {
        Arrays.sort(nums);

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != i) return i;
        }
        return nums.length;
    }
}
