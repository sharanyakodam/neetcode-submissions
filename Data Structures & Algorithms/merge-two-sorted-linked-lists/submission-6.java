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
        if(list1 == null) return list2;
if(list2 == null) return list1;
        ListNode p=list1;
        ListNode q=list2;
        ListNode current;
        if(p.val<q.val)
        { current=p;
        p=p.next;
        }
        else{ current=q;

        q=q.next;}
        ListNode head=current;
        while(p!=null && q!=null){
            if(p.val<q.val){
                current.next=p;
                p=p.next;
            }
            else{
                current.next=q;
                q=q.next;
            }
           
         current=current.next;
        }
        while(p!=null){
            current.next=p;
            current=current.next;
            p=p.next;
        }
         while(q!=null){
            current.next=q;
             current=current.next;
            q=q.next;
        }
        return head;
    }
}