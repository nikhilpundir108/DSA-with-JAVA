/*
 * Problem: Minimum Deletions for At Most K Distinct Characters (LeetCode #3545)
 * Difficulty: Easy
 * Language: Java
 * Runtime: 5 ms (Beats 26.68%)
 * Memory: 43.9 MB (Beats 7.03%)
 * Solved At: 2026-12-22 21:48:43 IST
 * Link: https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/
 */

class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        if (map.size() == k) {
            return 0;
        }

        int[] freq = new int[map.size()];
        int i = 0;

        for (int val : map.values()) {
            freq[i++] = val;
        }

        Arrays.sort(freq);

        int ans = 0;
        int x = map.size() - k;
        for (int j = 0; j < x; j++) {
            ans += freq[j];
        }

        return ans;
    }
}