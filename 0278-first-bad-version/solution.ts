/*
 * Problem: First Bad Version (LeetCode #278)
 * Difficulty: Easy
 * Language: TypeScript
 * Runtime: 48 ms (Beats 52.70%)
 * Memory: 56.3 MB (Beats 30.18%)
 * Solved At: 2027-01-01 18:07:26 IST
 * Link: https://leetcode.com/problems/first-bad-version/
 */

/**
 * The knows API is defined in the parent class Relation.
 * isBadVersion(version: number): boolean {
 *     ...
 * };
 */

var solution = function (isBadVersion: any) {

    return function (n: number): number {
        let l: number = 1;
        let r: number = n;

        while (l <= r) {
            let mid: number = l + Math.floor((r - l) / 2);
            let res: boolean = isBadVersion(mid);

            if (res) {
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        return l;
    };
};