/*
 * Problem: Two Sum (LeetCode #1)
 * Difficulty: Easy
 * Language: TypeScript
 * Runtime: 1 ms (Beats 92.14%)
 * Memory: 59.5 MB (Beats 58.94%)
 * Solved At: 2026-12-25 15:26:50 IST
 * Link: https://leetcode.com/problems/two-sum/
 */

function twoSum(nums: number[], target: number): number[] {
    let n: number = nums.length;
    const map = new Map<number, number>();

    for (let i = 0; i < n; i++) {
        const k: number = target - nums[i];
        if (map.has(k)) {
            return [map.get(k)!, i];
        }
        map.set(nums[i], i);
    }
    return [-1, -1];
};