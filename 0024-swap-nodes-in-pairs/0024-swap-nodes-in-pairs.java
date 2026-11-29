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
        if(head==null || head.next==null) return head;
        ListNode dummy = new ListNode();
        dummy.next = head;
        ListNode curr = dummy;
        while(curr.next!=null && curr.next.next!=null){
            ListNode n1 = curr.next;
            ListNode temp = n1.next;
            n1.next = n1.next.next;
            temp.next = n1;
            curr.next = temp;
            curr = curr.next.next;
        }
        return dummy.next;
    }
    public static void swap(ListNode n1,ListNode n2){
        
    }
}