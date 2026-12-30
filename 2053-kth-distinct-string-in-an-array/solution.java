/*
 * Problem: Kth Distinct String in an Array (LeetCode #2053)
 * Difficulty: Easy
 * Language: Java
 * Runtime: 7 ms (Beats 77.10%)
 * Memory: 46 MB (Beats 5.65%)
 * Solved At: 2026-12-30 20:14:41 IST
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