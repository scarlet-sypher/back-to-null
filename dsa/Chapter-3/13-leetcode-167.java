/*
Problem: Two Sum II - Input Array Is Sorted
---------------------------------
Given a 1-indexed array of integers numbers that is already sorted in non-decreasing order,
find two numbers such that they add up to a specific target number. 
Return the indices of the two numbers (1-indexed) as an integer array [index1, index2],
where 1 <= index1 < index2 <= numbers.length.

Constraints:
- Exactly one solution exists.
- Cannot use the same element twice.

---------------------------------
Time Complexity Analysis:
1. Two-Pointer Approach (twoSum_twoPointer):
   - Start with two pointers: left = 0, right = n-1.
   - Each iteration compares numbers[left] + numbers[right] with target.
   - If sum > target → move right pointer.
   - If sum < target → move left pointer.
   - If sum == target → return indices.
   - Each pointer moves at most n steps → O(n).
   - Overall time = O(n).

2. HashMap Approach (twoSum):
   - Iterate through array once.
   - For each number, check if (target - number) is in map.
   - If yes, return indices. If not, add number → index into map.
   - Lookup and insert are O(1) average.
   - Total = O(n).

---------------------------------
Space Complexity Analysis:
1. Two-Pointer Approach:
   - Only two integers for pointers.
   - Overall = O(1).

2. HashMap Approach:
   - Stores up to n elements in worst case.
   - Overall = O(n).
*/

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();

        // ===== Test Cases =====
        // Change values here to test different scenarios
        int[] nums1 = {2, 7, 11, 15};   // Standard case, target = 9 → [1,2]
        int[] nums2 = {2, 3, 4};        // Already sorted, target = 6 → [1,3]
        int[] nums3 = {-1, 0};          // Edge case, target = -1 → [1,2]
        int[] nums4 = {1, 2, 3, 4, 4};  // Duplicates, target = 8 → [4,5]
        int[] nums5 = {5, 25, 75};      // Minimal 3 elements, target = 100 → [2,3]
        int[] nums6 = {1};              // Single element, no solution → null
        int[] nums7 = {};               // Empty array, no solution → null

        // ===== Running both methods on all test cases =====
        runTestCase(sol, nums1, 9, "Test 1");
        runTestCase(sol, nums2, 6, "Test 2");
        runTestCase(sol, nums3, -1, "Test 3");
        runTestCase(sol, nums4, 8, "Test 4");
        runTestCase(sol, nums5, 100, "Test 5");
        runTestCase(sol, nums6, 2, "Test 6");
        runTestCase(sol, nums7, 5, "Test 7");
    }

    private static void runTestCase(Solution sol, int[] nums, int target, String label) {
        System.out.println("-------------------------------------------------");
        System.out.println(label + " Input: " + Arrays.toString(nums) + ", Target = " + target);

        int[] res1 = sol.twoSum_twoPointer(nums.clone(), target);
        int[] res2 = sol.twoSum(nums.clone(), target);

        System.out.println(label + " Output (Two Pointer): " + Arrays.toString(res1));
        System.out.println(label + " Output (HashMap): " + Arrays.toString(res2));
    }
}

class Solution {
    // Two-Pointer approach
    public int[] twoSum_twoPointer(int[] numbers, int target) {
        int left = 0, right = numbers.length - 1;

        while (left <= right) {
            int sum = numbers[left] + numbers[right];

            if (sum > target) {
                right -= 1;
            } else if (sum == target) {
                return new int[]{left + 1, right + 1}; // 1-indexed
            } else {
                left += 1;
            }
        }
        return null; // No solution
    }

    // HashMap approach
    public int[] twoSum(int[] numbers, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < numbers.length; i++) {
            int x = target - numbers[i];

            if (map.containsKey(x)) {
                return new int[]{map.get(x) + 1, i + 1}; // 1-indexed
            }

            map.put(numbers[i], i);
        }

        return null; // No solution
    }
}
