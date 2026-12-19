public class Solution {
    public boolean hasCycle(ListNode head) {
      
      //TC:O(n)  SC: O(1)
      ListNode slow=head,fast=head;

      while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                return true;
            }
      }

      return false;

    }
}

/*
  
        TC: O(n)  SC : O(n)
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

*/