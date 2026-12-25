/*
 * Problem: Longest Substring Without Repeating Characters (LeetCode #3)
 * Difficulty: Medium
 * Language: TypeScript
 * Runtime: 78 ms (Beats 58.09%)
 * Memory: 69.6 MB (Beats 48.98%)
 * Solved At: 2026-12-25 20:32:16 IST
 * Link: https://leetcode.com/problems/longest-substring-without-repeating-characters/
 */

function lengthOfLongestSubstring(s: string): number {
    let n: number = s.length;
    const set = new Set<string>();

    let left: number = 0;
    let max: number = 0;

    for (let right = 0; right < n; right++) {
        let char: string = s.charAt(right);
        while (set.has(char)) {
            set.delete(s.charAt(left));
            left++;
        }
        set.add(char);
        max = Math.max(max, right - left + 1);
    }
    return max;
};