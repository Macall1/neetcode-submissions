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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode result = new ListNode();
        ListNode cur = result;
        while(list1 != null || list2 != null){
            if(list1 == null && list2 != null){
                ListNode node = new ListNode(list2.val);
                result.next = node;
                result = node;
                list2 = list2.next;
            }
            else if(list2 == null && list1 != null){
                ListNode node = new ListNode(list1.val);
                result.next = node;
                result = node;
                list1 = list1.next;
            }
            else if(list1.val <= list2.val){
                ListNode node = new ListNode(list1.val);
                result.next = node;
                result = node;
                list1 = list1.next;
            }
            else if(list2.val < list1.val){
                ListNode node = new ListNode(list2.val);
                result.next = node;
                result = node;
                list2 = list2.next;
            }
        }
        cur = cur.next;
        return cur;
        
    }
}