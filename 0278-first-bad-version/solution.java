/*
 * Problem: First Bad Version (LeetCode #278)
 * Difficulty: Easy
 * Language: Java
 * Runtime: 14 ms (Beats 64.71%)
 * Memory: 42 MB (Beats 6.78%)
 * Solved At: 2027-01-01 18:07:35 IST
 * Link: https://leetcode.com/problems/first-bad-version/
 */

/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int l = 1;
        int r = n;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            boolean bad = isBadVersion(mid);
            if (bad) {
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
}