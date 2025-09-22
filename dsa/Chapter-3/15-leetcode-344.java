/*
Problem: Reverse String
-----------------------------------------
You are given a character array `s`. The task is to reverse the array in-place 
(without returning a new array). Two methods are shown:

1. reverseString_extraSpace:
   - Creates a temporary array and copies characters in reverse order.
   - Then copies them back to the original array.
   - Uses extra memory.

2. reverseString:
   - Uses the two-pointer approach (left and right).
   - Swaps elements until the array is reversed.
   - Does this in-place, with O(1) extra memory.

-----------------------------------------
Time Complexity Analysis:
- For both methods:
  - A single loop traverses the array of length n.
  - In `reverseString_extraSpace`, there are two passes:
       1. One pass to fill the temporary array.
       2. Another pass to copy back into the original array.
       => O(2n) ≈ O(n).
  - In `reverseString`, each iteration swaps two characters, and the loop runs n/2 times.
       => O(n/2) ≈ O(n).
- Therefore, overall time complexity: O(n).

Space Complexity Analysis:
- reverseString_extraSpace:
   - Requires an additional character array of size n.
   - Space Complexity: O(n).
- reverseString:
   - Uses only a few extra variables (pointers and temp char).
   - Space Complexity: O(1).
*/

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();

        // ===== Test Cases =====
        // Change values here to test different scenarios
        char[] test1 = {'h', 'e', 'l', 'l', 'o'};   // normal case
        char[] test2 = {'H', 'a', 'n', 'n', 'a', 'h'}; // even-length array
        char[] test3 = {'a'};                        // single element
        char[] test4 = {};                           // empty array
        char[] test5 = {'x', 'x', 'x', 'x'};         // all same characters
        char[] test6 = {'J', 'a', 'v', 'a'};         // already a palindrome after reverse

        // Clone arrays so both methods can be tested independently
        char[] test1_copy = test1.clone();
        char[] test2_copy = test2.clone();
        char[] test3_copy = test3.clone();
        char[] test4_copy = test4.clone();
        char[] test5_copy = test5.clone();
        char[] test6_copy = test6.clone();

        // ===== Testing reverseString (in-place, O(1) space) =====
        System.out.println("=== Testing reverseString (in-place, O(1) space) ===");
        runTest(sol, test1);
        runTest(sol, test2);
        runTest(sol, test3);
        runTest(sol, test4);
        runTest(sol, test5);
        runTest(sol, test6);

        // ===== Testing reverseString_extraSpace (O(n) space) =====
        System.out.println("\n=== Testing reverseString_extraSpace (O(n) space) ===");
        runTestExtra(sol, test1_copy);
        runTestExtra(sol, test2_copy);
        runTestExtra(sol, test3_copy);
        runTestExtra(sol, test4_copy);
        runTestExtra(sol, test5_copy);
        runTestExtra(sol, test6_copy);
    }

    private static void runTest(Solution sol, char[] arr) {
        System.out.println("Input : " + Arrays.toString(arr));
        sol.reverseString(arr);
        System.out.println("Output: " + Arrays.toString(arr));
        System.out.println("-------------------------------------------------");
    }

    private static void runTestExtra(Solution sol, char[] arr) {
        System.out.println("Input : " + Arrays.toString(arr));
        sol.reverseString_extraSpace(arr);
        System.out.println("Output: " + Arrays.toString(arr));
        System.out.println("-------------------------------------------------");
    }
}

class Solution {
    // Method 1: Using extra space
    public void reverseString_extraSpace(char[] s) {
        char[] temp = new char[s.length];
        int x = 0;
        for (int i = s.length - 1; i >= 0; i--) {
            temp[x++] = s[i];
        }
        for (int i = 0; i < temp.length; i++) {
            s[i] = temp[i];
        }
    }

    // Method 2: In-place two-pointer approach
    public void reverseString(char[] s) {
        int left = 0, right = s.length - 1;
        while (left < right) {
            char temp = s[left];
            s[left++] = s[right];
            s[right--] = temp;
        }
    }
}
