/*
 * Problem: Traffic Signal Color (LeetCode #3894)
 * Difficulty: Easy
 * Language: Java
 * Runtime: 1 ms (Beats 100.00%)
 * Memory: 43 MB (Beats 50.71%)
 * Solved At: 2026-12-29 23:04:21 IST
 * Link: https://leetcode.com/problems/traffic-signal-color/
 */

class Solution {
    public String trafficSignal(int timer) {
        if (timer == 0) {
            return "Green";
        } else if (timer == 30) {
            return "Orange";
        } else if (timer > 30 && timer <= 90) {
            return "Red";
        }
        return "Invalid";
    }
}