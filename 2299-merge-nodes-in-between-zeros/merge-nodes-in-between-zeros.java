
class Solution {
    public ListNode mergeNodes(ListNode head) {
        ListNode prev=head;
        ListNode crr=head.next;

        while(crr!=null){
            int sum=0;
            while(crr.val!=0){
                sum=sum+crr.val;
                crr=crr.next;
            }
            crr.val=sum;
            prev.next=crr;
            prev=prev.next;
            crr=crr.next;
        }
        prev.next=null;
        return head.next;
    }
}