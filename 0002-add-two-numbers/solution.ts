/*
 * Problem: Add Two Numbers (LeetCode #2)
 * Difficulty: Medium
 * Language: TypeScript
 * Runtime: 5 ms (Beats 40.44%)
 * Memory: 68.1 MB (Beats 17.90%)
 * Solved At: 2026-12-25 16:04:32 IST
 * Link: https://leetcode.com/problems/add-two-numbers/
 */

/**
 * Definition for singly-linked list.
 * class ListNode {
 *     val: number
 *     next: ListNode | null
 *     constructor(val?: number, next?: ListNode | null) {
 *         this.val = (val===undefined ? 0 : val)
 *         this.next = (next===undefined ? null : next)
 *     }
 * }
 */

function addTwoNumbers(l1: ListNode | null, l2: ListNode | null): ListNode | null {
    let dummy: ListNode = new ListNode(-1);
    let head: ListNode = dummy;

    let carry: number = 0;
    let x: number = 0;
    let y: number = 0;


    while (l1 !== null || l2 !== null || carry > 0) {
        let sum: number = carry;
        if (l1 !== null && l2 !== null) {
            x = l1.val;
            y = l2.val;
            l1 = l1.next;
            l2 = l2.next;
        } else if (l1 !== null) {
            x = l1.val;
            y = 0;
            l1 = l1.next;
        } else if (l2 !== null) {
            x = 0;
            y = l2.val;
            l2 = l2.next;
        } else {
            x = 0;
            y = 0;
        }
        sum += (x + y);
        carry = Math.floor(sum / 10);
        head.next = new ListNode(sum % 10);
        head = head.next;
    }
    return dummy.next;
};