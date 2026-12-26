/*
 * Problem: Toggle Light Bulbs (LeetCode #3842)
 * Difficulty: Easy
 * Language: Java
 * Runtime: 3 ms (Beats 98.23%)
 * Memory: 46.6 MB (Beats 10.91%)
 * Solved At: 2026-12-26 11:55:24 IST
 * Link: https://leetcode.com/problems/toggle-light-bulbs/
 */

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n = bulbs.size();
        ArrayList<Integer> list = new ArrayList<>();
        boolean[] temp = new boolean[101];
        Arrays.fill(temp, false);

        for (int bulb : bulbs) {
            temp[bulb] = !temp[bulb];
        }

        for (int i = 1; i < temp.length; i++) {
            if (temp[i]) {
                list.add(i);
            }
        }

        return list;
    }
}