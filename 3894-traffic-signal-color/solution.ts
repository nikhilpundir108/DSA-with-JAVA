/*
 * Problem: Traffic Signal Color (LeetCode #3894)
 * Difficulty: Easy
 * Language: TypeScript
 * Runtime: 3 ms (Beats 5.00%)
 * Memory: 64.2 MB (Beats 5.00%)
 * Solved At: 2026-12-27 11:41:02 IST
 * Link: https://leetcode.com/problems/traffic-signal-color/
 */

function trafficSignal(timer: number): string {
    if (timer == 0) {
        return "Green";
    } else if (timer == 30) {
        return "Orange";
    } else if (timer > 30 && timer <= 90) {
        return "Red";
    }
    return "Invalid";
};