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
    public ListNode removeElements(ListNode head, int num) {
        
        

        while(head!=null && head.val==num){
            head=head.next;
        }
        
        ListNode prev=null, crr=head;
        while(crr!=null){
            if(crr.val==num){
                prev.next=crr.next;
                crr=crr.next;
            }
            else{
                prev=crr;
                crr=crr.next;
            }
        }
        return head;
    }
}