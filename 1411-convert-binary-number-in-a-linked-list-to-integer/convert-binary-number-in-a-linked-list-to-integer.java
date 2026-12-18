/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }

   
       //1st approach O(2n)

       int length=0;
       ListNode crr=head;

       while(crr!=null){
        length++;
        crr=crr.next;
       }

       //System.out.println("Length: "+length);

       int p=length-1;
       crr=head;
       int ans=0;

       while(crr!=null){
            if(crr.val==1){
                ans=ans+(int)Math.pow(2,p);
            }
            p--;
            crr=crr.next;
       }


       return ans;

 */
class Solution {
    public int getDecimalValue(ListNode head) {
     
     ListNode crr=head;
     int ans=0;

     while(crr!=null){
        ans=ans*2+crr.val;
        crr=crr.next;
     }

     return ans;
     
    }
}