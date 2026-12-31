
class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null || head.next==null){
            return head;
        }
        
        int length=0;
        ListNode crr=head;
        while(crr!=null){
            length++;
            crr=crr.next;
        }

        k=k%length;

        ListNode slow=head,fast=head;
        int count=1;
        while(count<=k){
            count++;
            fast=fast.next;
        }
        

        while(fast.next!=null){
            slow=slow.next;
            fast=fast.next;
        }

        fast.next=head;
        head=slow.next;
        slow.next=null;


        return head;
    }
}