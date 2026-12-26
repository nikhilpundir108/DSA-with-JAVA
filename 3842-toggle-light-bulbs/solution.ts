/*
 * Problem: Toggle Light Bulbs (LeetCode #3842)
 * Difficulty: Easy
 * Language: TypeScript
 * Runtime: 2 ms (Beats 100.00%)
 * Memory: 66.1 MB (Beats 75.00%)
 * Solved At: 2026-12-26 12:09:46 IST
 * Link: https://leetcode.com/problems/toggle-light-bulbs/
 */

function toggleLightBulbs(bulbs: number[]): number[] {
    let n: number = bulbs.length;
    let ans: number[] = [];

    let temp: boolean[] = new Array(101).fill(false);

    for (let bulb of bulbs) {
        temp[bulb] = !temp[bulb];
    }

    for (let i = 1; i < temp.length; i++) {
        if (temp[i]) {
            ans.push(i);
        }
    }
    return ans;
};