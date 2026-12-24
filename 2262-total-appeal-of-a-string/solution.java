/*
 * Problem: Total Appeal of A String (LeetCode #2262)
 * Difficulty: Hard
 * Language: Java
 * Runtime: 6 ms (Beats 95.19%)
 * Memory: 46.4 MB (Beats 48.08%)
 * Solved At: 2026-12-23 15:24:32 IST
 * Link: https://leetcode.com/problems/total-appeal-of-a-string/
 */

class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] temp = new int[26];

        Arrays.fill(temp, -1);

        long curr = 0;
        long ans = 0;

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            curr += i - temp[ch - 'a'];
            temp[ch - 'a'] = i;

            ans += curr;
        }

        return ans;
    }
}
