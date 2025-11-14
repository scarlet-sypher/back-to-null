/*
Problem: Maximum Score from Cards (LeetCode)
-------------------------------------------
You are given an integer array `cardPoints` and an integer `k`.
You must pick exactly `k` cards from either the front or back of the array
to maximize the total score.

Two provided solutions:
1️⃣ Sliding Window to subtract minimum middle subarray
2️⃣ Pick from start + end combinations


Time Complexity Analysis
-----------------------
For both methods:
1. We compute total or prefix sums → O(n) time
2. We slide a window of size `n - k` or iterate `k` combinations → O(n) maximum

Total Time:
- O(n) where n = number of card points
- No nested loops → efficient and optimal


Space Complexity Analysis
------------------------
We only use a few integer variables:
- No extra arrays / data structures
- O(1) constant auxiliary space
*/

public class Main {
    public static void main(String[] args) {

        Solution sol = new Solution();

        // ===== Test Cases =====
        // Modify these values to test different input scenarios

        int[][] testArrays = {
            {1,2,3,4,5,6,1},     // Example from LeetCode: standard case
            {2,2,2},             // All same values
            {9,7,7,9,7,7,9},     // Multiple best choices
            {100,40,17,9,73,75}, // Random case
            {1, 2, 3},           // k = smaller edge
            {1},                 // Single element
            {},                  // Empty array (edge case)
            {5,4,3,2,1},         // Descending sorted
            {1,2,3,4,5},         // Ascending sorted
        };

        int[] kVals = {3, 2, 2, 3, 1, 1, 1, 2, 4};

        System.out.println("-------------------------------------------------");
        System.out.println(" Running Test Cases for maxScore() ");
        System.out.println("-------------------------------------------------");

        for (int i = 0; i < testArrays.length; i++) {
            System.out.println("Test " + (i + 1) + ":");
            System.out.print("Input Array: ");
            printArray(testArrays[i]);
            System.out.println("k = " + kVals[i]);
            System.out.println("Output (maxScore): " + sol.maxScore(testArrays[i], kVals[i]));
            System.out.println("Output (maxScore_minus_min_subarray): " +
                    sol.maxScore_minus_min_subarray(testArrays[i], kVals[i]));
            System.out.println("-------------------------------------------------");
        }
    }

    private static void printArray(int[] arr) {
        if (arr.length == 0) {
            System.out.println("[]");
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

    // Approach 1: Total Sum - Minimum Middle Subarray Sum
    public int maxScore_minus_min_subarray(int[] cardPoints, int k) {
        int n = cardPoints.length;
        if (n == 0) return 0;
        if (k >= n) {
            int s = 0;
            for (int x : cardPoints) s += x;
            return s;
        }

        int totalSum = 0;
        for (int num : cardPoints) totalSum += num;

        int windowSize = n - k;
        int winSum = 0;

        for (int i = 0; i < windowSize; i++) winSum += cardPoints[i];

        int minSum = winSum;

        for (int i = windowSize; i < n; i++) {
            winSum += cardPoints[i] - cardPoints[i - windowSize];
            minSum = Math.min(minSum, winSum);
        }

        return totalSum - minSum;
    }


    // Approach 2: Sliding sum from front and back combinations
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        if (n == 0) return 0;
        if (k >= n) {
            int s = 0;
            for (int x : cardPoints) s += x;
            return s;
        }

        int frontSum = 0;
        for (int i = 0; i < k; i++) {
            frontSum += cardPoints[i];
        }

        int max = frontSum, backSum = 0;

        for (int i = 1; i <= k; i++) {
            frontSum -= cardPoints[k - i];
            backSum += cardPoints[n - i];
            max = Math.max(max, frontSum + backSum);
        }

        return max;
    }
}
