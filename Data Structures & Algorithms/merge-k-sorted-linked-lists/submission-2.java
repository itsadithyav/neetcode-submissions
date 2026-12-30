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
    public ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0) return null;
        ListNode y = lists[0];

        for (int i = 1; i < lists.length; i++) {
            ListNode curr = y;
            ListNode x = new ListNode(0);
            ListNode node = x; // initially null

            while (lists[i] != null && y != null) {
                if (lists[i].val < y.val) {
                    node.next = lists[i];
                    lists[i] = lists[i].next;
                } else {
                    node.next = y;
                    y = y.next;
                }
                node = node.next;
            }

            node.next = (lists[i] != null) ? lists[i] : y;
            y = x.next;
        }
        return y;
    }
}
