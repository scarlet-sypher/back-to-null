/*
Problem: Container With Most Water (LeetCode 11)

You are given an integer array `height` of length n. 
There are n vertical lines drawn such that the two endpoints of the i-th line 
are (i, 0) and (i, height[i]).

Find two lines that together with the x-axis form a container, 
such that the container contains the most water.
Return the maximum amount of water a container can store.

Constraints:
 - 2 <= height.length <= 10^5
 - 0 <= height[i] <= 10^4

-----------------------------------------------------
Time Complexity Analysis:
1. Brute Force Approach (maxArea_bruteForce):
   - For every pair of lines (i, j), compute the area.
   - There are n choices for i, and for each i, up to (n-1) choices for j.
   - This results in O(n^2) comparisons.
   - Step-by-step:
     • Outer loop runs n times.
     • Inner loop runs (n-i-1) times.
     • Total comparisons = n(n-1)/2 ≈ O(n^2).

2. Two Pointer Approach (maxArea):
   - Start with the widest container (left = 0, right = n-1).
   - Move the pointer with the smaller height inward, because moving the taller 
     line won’t help increase area (width decreases and min height won’t increase).
   - Each step reduces the problem size by 1.
   - Step-by-step:
     • One while loop runs until left < right.
     • Each iteration moves either left++ or right--.
     • Maximum n-1 iterations.
   - Time Complexity = O(n).

-----------------------------------------------------
Space Complexity Analysis:
1. Brute Force:
   - No extra data structures used.
   - Only a few variables (area, length, width).
   - Space Complexity = O(1).

2. Two Pointer:
   - Same as above, just uses left and right pointers.
   - Space Complexity = O(1).

-----------------------------------------------------
*/


/*
Clarification:
Forget about water — that only adds confusion. 
The problem is simply about finding the rectangle with the maximum area.

Every pair of lines forms a rectangle:
    - Height = the shorter of the two lines
    - Width = distance between the lines
We just need to return the area of the largest such rectangle.
*/

public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();

        // ===== Test Cases =====
        // Change values here to test different scenarios

        int[] nums1 = {1,8,6,2,5,4,8,3,7};   // Example from LeetCode → Expected: 49
        int[] nums2 = {1,1};                 // Smallest possible case → Expected: 1
        int[] nums3 = {4,3,2,1,4};           // Symmetric case → Expected: 16
        int[] nums4 = {1,2,1};               // Middle lower → Expected: 2
        int[] nums5 = {5,5,5,5,5};           // All equal heights → Expected: (n-1) * height = 20
        int[] nums6 = {10};                  // Single element → Expected: 0 (needs at least 2 lines)
        int[] nums7 = {};                    // Empty array → Expected: 0 (edge case)
        int[] nums8 = {2,3,10,5,7,8,9};      // Increasing + decreasing → Expected: 36

        // ===== Running Test Cases =====
        runTestCase(sol, nums1, 1);
        runTestCase(sol, nums2, 2);
        runTestCase(sol, nums3, 3);
        runTestCase(sol, nums4, 4);
        runTestCase(sol, nums5, 5);
        runTestCase(sol, nums6, 6);
        runTestCase(sol, nums7, 7);
        runTestCase(sol, nums8, 8);
    }

    // Helper method to format and run each test
    private static void runTestCase(Solution sol, int[] nums, int testCaseNum) {
        System.out.println("-------------------------------------------------");
        System.out.print("Test " + testCaseNum + " Input: ");
        printArray(nums);
        System.out.println("Max Area (Brute Force): " + sol.maxArea_bruteForce(nums));
        System.out.println("Max Area (Two Pointer): " + sol.maxArea(nums));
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
    // Brute Force Method
    public int maxArea_bruteForce(int[] height) {
        if (height == null || height.length < 2) return 0;

        int area = 0;
        for (int i = 0; i < height.length; i++) {
            for (int j = i + 1; j < height.length; j++) {
                int length = j - i;
                int width = Math.min(height[i], height[j]);
                area = Math.max(area, width * length);
            }
        }
        return area;
    }

    // Optimized Two Pointer Method
    public int maxArea(int[] height) {
        if (height == null || height.length < 2) return 0;

        int area = 0;
        int left = 0, right = height.length - 1;

        while (left < right) {
            int length = right - left;
            int width = Math.min(height[left], height[right]);
            area = Math.max(area, length * width);

            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return area;
    }
}
