/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        
        HashSet<ListNode> seen=new HashSet<>();
        ListNode crr1=headA,crr2=headB;

        while(crr1!=null && crr2!=null){
            if(crr1==crr2 || seen.contains(crr1)){
                return crr1;
            }
            else if(seen.contains(crr2)==true){
                return crr2;
            }
            seen.add(crr1);
            seen.add(crr2);
            crr1=crr1.next;
            crr2=crr2.next;
        }
        ListNode crr;
        if(crr1!=null){
            crr=crr1;
        }
        else{
            crr=crr2;
        }
        while(crr!=null){
            if(seen.contains(crr)==true){
                return crr;
            }
            crr=crr.next;
        }
        return null;

    }
}