/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode swapPairs(ListNode head) {

        // Base case
        if(head == null || head.next == null) {
            return head;
        }

        // Take first two nodes
        ListNode first = head;
        ListNode second = head.next;

        // Recursively swap remaining nodes
        ListNode remaining = swapPairs(second.next);

        // Connect first node to remaining list
        first.next = remaining;

        // Connect second node to first node
        second.next = first;

        // Return new head
        return second;
    }
}
