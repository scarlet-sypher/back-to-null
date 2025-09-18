/*
Problem: Check if Array is Sorted and Rotated
-------------------------------------------------
Given an integer array nums, return true if nums is sorted in non-decreasing order 
and rotated some number of positions (including zero). Otherwise, return false.

- A sorted array is rotated if some prefix of the array is moved to the end.
- For example, [3,4,5,1,2] is a rotation of [1,2,3,4,5].

-------------------------------------------------
Time Complexity Analysis:
- We loop through the array once using `for (int i = 0; i < nums.length; i++)`.
- In each iteration, we compare nums[i] with nums[(i+1) % nums.length].
- Each comparison is O(1).
- Therefore, total operations = O(n), where n = length of nums.

Step-by-step:
1. Initialize count = 0.
2. Compare every element with the next one (cyclically).
3. If nums[i] > nums[i+1], increment count.
4. At the end, if count > 1, return false. Else, return true.

So, the runtime is proportional to the array length.

-------------------------------------------------
Space Complexity Analysis:
- We only use a few variables (count, loop index).
- No additional data structures are used.
- Hence, extra space used = O(1).
*/

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();

        // ===== Test Cases =====
        // Change values here to test different scenarios
        int[][] testCases = {
            {3, 4, 5, 1, 2},   // rotated sorted array
            {2, 1, 3, 4},      // not rotated properly
            {1, 2, 3},         // already sorted ascending
            {1, 1, 1},         // all elements equal
            {10},              // single element
            {},                // empty array
            {5, 4, 3, 2, 1},   // strictly descending
            {2, 3, 4, 5, 1},   // valid rotated version
            {1, 2, 3, 4, 5}    // sorted, no rotation
        };

        for (int i = 0; i < testCases.length; i++) {
            int[] nums = testCases[i];
            boolean result = sol.check(nums);
            System.out.println("Test " + (i + 1) + " | Input: " + Arrays.toString(nums) + " | Output: " + result);
        }
    }
}

class Solution {
    public boolean check(int[] nums) {
        if (nums.length == 0) return true; // Edge case: empty array is trivially sorted & rotated

        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > nums[(i + 1) % nums.length]) {
                count += 1;
            }
        }

        return count <= 1;
    }
}
