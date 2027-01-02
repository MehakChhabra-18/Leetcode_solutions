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
    public ListNode reverse(ListNode head)
    {
        ListNode curr=head,prev=null,next;
        while(curr!=null)
        {
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }

        return prev;
    }
    public boolean isPalindrome(ListNode head) {
        ListNode slow=head,fast=head;
        if(head==null || head.next==null) return true;
        while(fast!=null && fast.next!=null)
        {
            slow=slow.next;
            fast=fast.next.next;
        }

        ListNode rev=reverse(slow);
        slow.next=null;
        while(head!=null && rev!=null)
        {
            if(head.val!=rev.val) return false;
            head=head.next;
            rev=rev.next;
        }

        return true;
        

    }
}