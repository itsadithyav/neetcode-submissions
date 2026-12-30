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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        Deque<Integer> q1 = new ArrayDeque<>();
        Deque<Integer> q2 = new ArrayDeque<>();

        while (l1 != null) {
            q1.push(l1.val);
            l1 = l1.next;
        }

        while (l2 != null) {
            q2.push(l2.val);
            l2 = l2.next;
        }

        int carry = 0;
        ListNode newNode = new ListNode(0);
        ListNode node = newNode;

        while (q1.size() != 0 || q2.size() != 0 || carry != 0) {
            int queue1 = (q1.peek() != null) ? q1.pop() : 0;
            int queue2 = (q2.peek() != null) ? q2.pop() : 0;

            int sum = queue1 + queue2 + carry;
            carry = sum / 10;
            node.val = sum % 10;

            ListNode head = new ListNode();
            head.next = node;
            node = head;
        }
        return node.next;
    }
}