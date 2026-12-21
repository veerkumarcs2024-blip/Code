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
    public ListNode insertionSortList(ListNode head) {
        if(head==null||head.next==null){
            return head;
        }
        ListNode du=new ListNode(0);
        du.next=head;
        ListNode lastSorted=head;
        ListNode curr=head.next;
        while(curr!=null){
            if(lastSorted.val<=curr.val){
                lastSorted=curr;
                curr=curr.next;
            }else{
                ListNode next=curr.next;
                ListNode prev=du;
                while(prev.next.val<curr.val){
                    prev=prev.next;
                }
                curr.next=prev.next;
                prev.next=curr;
                lastSorted.next=next;
                curr=next;
            }
        }
        return du.next;
    }
}