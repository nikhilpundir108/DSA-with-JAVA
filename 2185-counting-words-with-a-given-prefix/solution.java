/*
 * Problem: Counting Words With a Given Prefix (LeetCode #2185)
 * Difficulty: Easy
 * Language: Java
 * Runtime: 0 ms (Beats 100.00%)
 * Memory: 43.6 MB (Beats 72.37%)
 * Solved At: 2026-12-21 21:34:02 IST
 * Link: https://leetcode.com/problems/counting-words-with-a-given-prefix/
 */

class Solution {
    public int prefixCount(String[] words, String pref) {
        int count = 0;

        for (String str : words) {
            if (str.startsWith(pref)) {
                count++;
            }
        }
        return count;
    }
}