/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 1. Slow and fast pointer to find the middle
 2. reverse the 1st half
 3. check if its even or odd length : slow=slow.next
 4. l1=rev l2=slow compare every node: if all equal return true
 5. if false at any point : not a palindrome
 */
class Solution {
    public boolean isPalindrome(ListNode head) {
        
        ListNode slow=head,fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }


        ListNode rev_head=null,after,crr=head;

        while(crr!=slow){
            after=crr.next;
            crr.next=rev_head;
            rev_head=crr;
            crr=after;
        }

        if(fast!=null){
            slow=slow.next;
        }

        ListNode l1=slow,l2=rev_head;

        while(l1!=null && l2!=null){
            if(l1.val!=l2.val){
                return false;
            }
            l1=l1.next;
            l2=l2.next;
        }

        return true;






    }
}