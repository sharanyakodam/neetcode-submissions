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
    public boolean hasCycle(ListNode head) {
        ListNode temp=head;ListNode temp1=head;
        while( temp!=null && temp.next!=null){
            // if(temp.next==head) return true;
            //if(temp1==temp) return true;
            temp=temp.next.next;
            temp1=temp1.next;
             if(temp1==temp) return true;
        }
        return false;
    }
}
