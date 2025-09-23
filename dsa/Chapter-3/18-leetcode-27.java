/*
Problem: Remove Element (LeetCode 27)

Given an integer array nums and an integer val, 
remove all occurrences of val in nums in-place. 
The order of the elements may be changed. 
Return the number of elements in nums which are not equal to val.

The first k elements of nums should hold the final result. 
It does not matter what you leave beyond the first k elements.

-----------------------------------------------------
Time Complexity Analysis:

1. Brute Force (removeElement_bruteForce):
   - Step 1: Iterate through array and copy elements != val to a temp array → O(n).
   - Step 2: Copy elements back to nums → O(n).
   - Total: O(n + n) = O(n).

2. Two Pointer (removeElement):
   - Iterate with `fast` pointer over nums.
   - If nums[fast] != val, assign to nums[slow], increment slow.
   - Each element checked exactly once → O(n).

3. Two Pointer with Conditional Swapping (removeElement_twoPointerConditional):
   - Iterates with `fast`, conditionally swaps when nums[slow] == val.
   - Still each element is processed once → O(n).

-----------------------------------------------------
Space Complexity Analysis:

1. Brute Force:
   - Uses extra array of size n → O(n).

2. Two Pointer:
   - Only uses pointers (slow, fast) → O(1).

3. Two Pointer Conditional:
   - Only uses pointers and a temp variable for swapping → O(1).

-----------------------------------------------------
*/

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();

        // ===== Test Cases =====
        // Change values here to test different scenarios

        int[] nums1 = {3, 2, 2, 3};   // Typical case → val=3
        int[] nums2 = {0,1,2,2,3,0,4,2};  // Multiple occurrences of val=2
        int[] nums3 = {1,1,1,1};     // All elements equal to val=1
        int[] nums4 = {1,2,3,4,5};   // No element equals val=6
        int[] nums5 = {10};          // Single element equals val
        int[] nums6 = {20};          // Single element not equal to val
        int[] nums7 = {};            // Empty array (edge case)

        // ===== Running Test Cases =====
        runTestCase(sol, nums1, 3, 1);
        runTestCase(sol, nums2, 2, 2);
        runTestCase(sol, nums3, 1, 3);
        runTestCase(sol, nums4, 6, 4);
        runTestCase(sol, nums5, 10, 5);
        runTestCase(sol, nums6, 10, 6);
        runTestCase(sol, nums7, 0, 7);
    }

    // Helper method to format and run each test
    private static void runTestCase(Solution sol, int[] nums, int val, int testCaseNum) {
        System.out.println("-------------------------------------------------");
        System.out.print("Test " + testCaseNum + " Input Array: ");
        printArray(nums);
        System.out.println("Value to remove: " + val);

        // Brute Force
        int[] arr1 = Arrays.copyOf(nums, nums.length);
        int k1 = sol.removeElement_bruteForce(arr1, val);
        System.out.print("Brute Force Result: ");
        printArray(Arrays.copyOf(arr1, k1));

        // Two Pointer
        int[] arr2 = Arrays.copyOf(nums, nums.length);
        int k2 = sol.removeElement(arr2, val);
        System.out.print("Two Pointer Result: ");
        printArray(Arrays.copyOf(arr2, k2));

        // Two Pointer Conditional Swap
        int[] arr3 = Arrays.copyOf(nums, nums.length);
        int k3 = sol.removeElement_twoPointerConditional(arr3, val);
        System.out.print("Two Pointer Conditional Result: ");
        printArray(Arrays.copyOf(arr3, k3));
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
    // Two Pointer Conditional Swap
    public int removeElement_twoPointerConditional(int[] nums, int val) {
        int slow = 0;
        for (int fast = 0; fast < nums.length; fast++) {
            if (nums[slow] != val && nums[fast] != val) {
                slow++;
            } else if (nums[slow] == val && nums[fast] != val) {
                int temp = nums[slow];
                nums[slow] = nums[fast];
                nums[fast] = temp;
                slow++;
            }
        }
        return slow;
    }

    // Standard Two Pointer
    public int removeElement(int[] nums, int val) {
        int slow = 0;
        for (int fast = 0; fast < nums.length; fast++) {
            if (nums[fast] != val) {
                nums[slow] = nums[fast];
                slow++;
            }
        }
        return slow;
    }

    // Brute Force with Extra Array
    public int removeElement_bruteForce(int[] nums, int val) {
        int[] temp = new int[nums.length];
        int c = 0;
        for (int num : nums) {
            if (num != val) {
                temp[c++] = num;
            }
        }
        for (int i = 0; i < c; i++) {
            nums[i] = temp[i];
        }
        return c;
    }
}
