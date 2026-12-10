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
    public ListNode reverseList(ListNode head) {
        if(head == null){
            return null;
        }
        ListNode cur = head;
        ListNode node = new ListNode(cur.val);

        cur = cur.next;
        while(cur != null){
            ListNode prev = new ListNode(cur.val, node);
            node = prev;
            cur = cur.next;
        }
        return node;
    }
}
