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
    public void reorderList(ListNode head) {
        ListNode temp=head;ListNode temp1=head;
       while( temp!=null && temp.next!=null){
       
            
            temp=temp.next.next;
            temp1=temp1.next;
          
        }
        ListNode s=temp1.next;
        temp1.next=null;
        temp1=s;
        
        
        
        ListNode prev=null;
      
       while(temp1!=null){
        ListNode curr=temp1.next;
        temp1.next=prev;
        prev=temp1;temp1=curr;
       }
       while(prev!=null && head!=null){
        ListNode curr=head.next;
        ListNode curr2=prev.next;
        head.next =prev;
        prev.next=curr;
        head=curr;
        prev=curr2;;
        
       }


    }
}
