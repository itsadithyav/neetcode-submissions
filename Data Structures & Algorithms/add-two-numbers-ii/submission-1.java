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
        ListNode head = null;

        while (!q1.isEmpty() || !q2.isEmpty() || carry != 0) {
            int sum = carry;
            if (q1.peek() != null)
                sum += q1.pop();
            if (q2.peek() != null)
                sum += q2.pop();

            carry = sum / 10;
            ListNode node = new ListNode(sum % 10);
            node.next = head;
            head = node;
        }
        return head;
    }
}