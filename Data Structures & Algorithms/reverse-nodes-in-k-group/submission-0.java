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
    public ListNode reverseKGroup(ListNode head, int k) {
        Stack<ListNode> s = new Stack<>();
        ListNode lastStart = new ListNode();
        ListNode res = lastStart;
        while (head != null) {
            s.push(head);
            head = head.next;
            if (s.size() == k) {
                while(!s.isEmpty()) {
                    ListNode top = s.pop();
                    lastStart.next = top;
                    lastStart = lastStart.next;
                    lastStart.next = null;
                }
            }
        }
        while(s.size() > 1) {
            s.pop();
        }
        if (!s.isEmpty()) {
            lastStart.next = s.pop();
            lastStart = lastStart.next;
        }
        return res.next;
    }
}
