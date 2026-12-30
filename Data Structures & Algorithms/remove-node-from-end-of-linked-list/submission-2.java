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
    public ListNode removeNthFromEnd(ListNode head, int n) {
            List<ListNode> s=new ArrayList<>();
            ListNode curr=head;
            while(curr!=null){
                s.add(curr);
                curr=curr.next;
            }
            int k=s.size()-n;
            if(k==0) return head.next;
         s.get(k-1).next=s.get(k).next;
        // if(k==s.size()-1) return head.next;
         if(head== null) return null;
         return head;
    }
}
