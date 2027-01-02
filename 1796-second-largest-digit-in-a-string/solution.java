/*
 * Problem: Second Largest Digit in a String (LeetCode #1796)
 * Difficulty: Easy
 * Language: Java
 * Runtime: 2 ms (Beats 82.64%)
 * Memory: 43.3 MB (Beats 15.73%)
 * Solved At: 2027-01-02 15:57:23 IST
 * Link: https://leetcode.com/problems/second-largest-digit-in-a-string/
 */

class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        int first = -1;
        int second = -1;

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (Character.isDigit(ch)) {
                int num = ch - '0';
                if (num > first) {
                    second = first;
                    first = num;
                } else if (num > second && num != first) {
                    second = num;
                }
            }
        }
        return second;
    }
}