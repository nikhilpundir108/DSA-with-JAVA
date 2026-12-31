/*
 * Problem: Kth Distinct String in an Array (LeetCode #2053)
 * Difficulty: Easy
 * Language: Java
 * Runtime: 6 ms (Beats 97.04%)
 * Memory: 46.2 MB (Beats 8.98%)
 * Solved At: 2026-12-31 20:18:30 IST
 * Link: https://leetcode.com/problems/kth-distinct-string-in-an-array/
 */

class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> map = new HashMap<>();

        for (String s : arr) {
            map.put(s, map.getOrDefault(s, 0) + 1);
        }

        for (String s : arr) {
            if (map.get(s) == 1) {
                k--;

                if (k == 0) {
                    return s;
                }
            }
        }

        return "";
    }
}