/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
         HashMap<Node,Node> n=new HashMap<>();
         Node temp=head;
         while(temp!=null){
            n.put(temp,new Node(temp.val));
            temp=temp.next;

         }
       temp=head;
       while(temp!=null){
        n.get(temp).next=n.get(temp.next);
        n.get(temp).random=n.get(temp.random);
        temp=temp.next;
       }
        return n.get(head);
    }
}
