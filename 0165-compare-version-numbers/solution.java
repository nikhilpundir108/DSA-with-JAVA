/*
 * Problem: Compare Version Numbers (LeetCode #165)
 * Difficulty: Medium
 * Language: Java
 * Runtime: 1 ms (Beats 73.17%)
 * Memory: 42.7 MB (Beats 9.86%)
 * Solved At: 2026-12-22 23:19:59 IST
 * Link: https://leetcode.com/problems/compare-version-numbers/
 */

class Solution {
    public int compareVersion(String version1, String version2) {
        String[] str1 = version1.split("\\.");
        String[] str2 = version2.split("\\.");
        int k = 0;
        int l = 0;

        while (k < str1.length || l < str2.length) {
            int x = 0;
            int y = 0;

            if (k < str1.length) {
                x = Integer.parseInt(str1[k++]);
            }
            if (l < str2.length) {
                y = Integer.parseInt(str2[l++]);
            }

            if (x < y) {
                return -1;
            }
            if (x > y) {
                return 1;
            }
        }
        return 0;
    }
}