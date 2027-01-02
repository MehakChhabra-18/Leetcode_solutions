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
        ListNode curr=list1;
        if(list1==null && list2==null) return null;
        if(list1==null) return list2;
        if(list2==null) return list1;
        while(curr.next!=null)
        {
            curr=curr.next;
        }

        curr.next=list2;
        curr=list1;
        for(ListNode i=curr;i!=null;i=i.next)
        {
            for(ListNode j=i.next;j!=null;j=j.next)
            {
                if(i.val>j.val)
                {
                    int temp=i.val;
                    i.val=j.val;
                    j.val=temp;
                }
            }
        }

        return list1;
    }
}