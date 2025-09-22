/*
Problem: Valid Palindrome
--------------------------------
Given a string `s`, return true if it is a palindrome, or false otherwise.
A string is a palindrome if it reads the same forward and backward after 
converting all uppercase letters into lowercase letters and removing all 
non-alphanumeric characters.

Example:
Input: "A man, a plan, a canal: Panama"
Output: true

-------------------------------------------------
Time Complexity Analysis:
1. For the StringBuilder approach (isPalindrome_usingStringBuilder):
   - We iterate through the entire string once to filter characters → O(n).
   - We then check characters from both ends → O(n).
   - Total = O(n) + O(n) = O(n).
   - n = length of the string.

2. For the two-pointer approach (isPalindrome):
   - We use two pointers moving toward the center, skipping invalid chars.
   - Each character is checked at most once → O(n).
   - Total = O(n).

So both methods run in **O(n) time**.

-------------------------------------------------
Space Complexity Analysis:
1. StringBuilder approach:
   - Extra space for the filtered string inside StringBuilder → O(n).
   - Constant space for pointers → O(1).
   - Total = O(n).

2. Two-pointer approach:
   - Only uses two pointers → O(1).
   - Total = O(1).
*/

public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();

        // ===== Test Cases =====
        // Change values here to test different scenarios
        String s1 = "A man, a plan, a canal: Panama"; // palindrome with spaces & punctuation
        String s2 = "race a car";                     // not a palindrome
        String s3 = " ";                              // empty string (valid palindrome)
        String s4 = "a";                              // single character
        String s5 = ".,,";                            // only punctuation
        String s6 = "abba";                           // even length palindrome
        String s7 = "abcba";                          // odd length palindrome
        String s8 = "12321";                          // numeric palindrome
        String s9 = "123ab321";                       // not a palindrome

        // ===== Printing Results =====
        System.out.println("Test 1 (Panama): " + sol.isPalindrome(s1));
        System.out.println("Test 2 (race a car): " + sol.isPalindrome(s2));
        System.out.println("Test 3 (single space): " + sol.isPalindrome(s3));
        System.out.println("Test 4 (single char 'a'): " + sol.isPalindrome(s4));
        System.out.println("Test 5 (only punctuation): " + sol.isPalindrome(s5));
        System.out.println("Test 6 (abba): " + sol.isPalindrome(s6));
        System.out.println("Test 7 (abcba): " + sol.isPalindrome(s7));
        System.out.println("Test 8 (12321): " + sol.isPalindrome(s8));
        System.out.println("Test 9 (123ab321): " + sol.isPalindrome(s9));

        // ===== Optionally test StringBuilder version too =====
        System.out.println("\n--- Testing StringBuilder version ---");
        System.out.println("Test 1 (Panama): " + sol.isPalindrome_usingStringBuilder(s1));
        System.out.println("Test 2 (race a car): " + sol.isPalindrome_usingStringBuilder(s2));
    }
}

class Solution {
    // Approach 1: Using StringBuilder to filter + check
    public boolean isPalindrome_usingStringBuilder(String s) {
        StringBuilder sb = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                sb.append(Character.toLowerCase(c));
            }
        }

        int left = 0, right = sb.length() - 1;

        while (left <= right) {
            if (sb.charAt(left) != sb.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }

    // Approach 2: Two-pointer method without building new string
    public boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;

        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) left++;
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) right--;

            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}



/*
📝 Time Complexity Reminder for Nested Loops:

1. Independent nested loops → O(n²)
   for i=0..n:
       for j=0..n:
           work   // total n * n

2. Dependent but shrinking loops → still O(n²)
   for i=0..n:
       for j=i..n:
           work   // total n + (n-1) + ... + 1 = O(n²)

3. Two-pointer / sliding window → O(n)
   while (left < right):
       while (left < right && cond) left++
       while (left < right && cond) right--
       // each pointer moves max n steps → total O(n)

⚡ Rule of Thumb:
- Inner loop resets every outer iteration → O(n²).
- Pointer/index only moves forward/backward once across array → O(n).
*/
