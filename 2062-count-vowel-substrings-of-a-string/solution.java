/*
 * Problem: Count Vowel Substrings of a String (LeetCode #2062)
 * Difficulty: Easy
 * Language: Java
 * Runtime: 19 ms (Beats 15.01%)
 * Memory: 46.3 MB (Beats 6.63%)
 * Solved At: 2026-12-23 15:46:00 IST
 * Link: https://leetcode.com/problems/count-vowel-substrings-of-a-string/
 */

class Solution {
    public boolean solve(HashSet<Character> set) {
        char[] ch = { 'a', 'e', 'i', 'o', 'u' };
        for (char x : ch) {
            if (!set.contains(x)) {
                return false;
            }
        }
        return true;
    }

    public int countVowelSubstrings(String word) {
        int n = word.length();
        int ans = 0;

        for (int i = 0; i < n; i++) {
            HashSet<Character> set = new HashSet<>();
            for (int j = i; j < n; j++) {
                char ch = word.charAt(j);
                if ("aeiou".indexOf(ch) == -1) {
                    break;
                }
                set.add(ch);
                if (solve(set)) {
                    ans++;
                }
            }
        }
        return ans;
    }
}