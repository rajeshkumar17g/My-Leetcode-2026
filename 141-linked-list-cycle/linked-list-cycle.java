public class Solution {
    public boolean hasCycle(ListNode head) {
        
        HashSet<ListNode> seen=new HashSet<>();

        ListNode crr=head;

        while(crr!=null){
            if(seen.contains(crr)==true){
                return true;
            }
            seen.add(crr);
            crr=crr.next;
        }

        //crr is null we dont have a cycle
        return false;

    }
}