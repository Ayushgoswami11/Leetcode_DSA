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
    static ListNode reverse(ListNode head){
        if(head==null || head.next==null)return head;
        ListNode prev=null;
        ListNode curr=head;
        ListNode fwd=null;
        while(curr!=null){
            fwd=curr.next;
            curr.next=prev;
            prev=curr;
            curr=fwd;
        }
        return prev;
    }
    public ListNode removeNodes(ListNode head) {
        if(head==null || head.next==null)return head;
        ListNode temp=reverse(head);
        ListNode curr=temp;
        int maxVal=temp.val; 
        while(curr!=null && curr.next!=null){
            if (curr.next.val < maxVal) {
                curr.next = curr.next.next;
            } else {
                curr = curr.next;
                maxVal = curr.val;
            }
        }
            
        return reverse(temp);














        // Stack <ListNode> st= new Stack<>();
        // ListNode temp=head;
        // while(temp!=null){
        //     while(st.size()>0 && st.peek().val<temp.val)
        //         st.pop();
        //     st.push(temp);
        //     temp=temp.next;

        // }
        // while(st.size()>0){
        //     ListNode top =st.pop();
        //     top.next=temp;
        //     temp=top;
            
        // }
        // return temp;
        
    }

}