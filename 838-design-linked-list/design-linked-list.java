class MyLinkedList {

    ListNode head;
    public MyLinkedList() {
        head=null;
    }

    public int get(int index) {

        if(this.head==null){
            return -1;
        }

        int pos=0;
        ListNode crr=this.head;
        while(crr!=null && pos<index){
            crr=crr.next;
            pos++;
        }

        if(crr==null){
            return -1;
        }
        return crr.val; 
    }


    public void addAtHead(int val) {
        
        ListNode newnode=new ListNode(val);
        if(this.head==null){
            this.head=newnode;
            return;
        }
        newnode.next=this.head;
        this.head=newnode;
    }
    
    public void addAtTail(int val) {
        
        ListNode newnode=new ListNode(val);

        if(this.head==null){
            this.head=newnode;
            newnode.next=null;
            return;
        }

        ListNode crr=this.head;

        while(crr.next!=null){
            crr=crr.next;
        }

        crr.next=newnode;
        newnode.next=null;

    }
    
    public void addAtIndex(int index, int val) {

        int pos=0;
        ListNode crr=this.head,prev=null;

        while(crr!=null && pos<index){
            prev=crr;
            crr=crr.next;
            pos++;
        }
        if(crr==null && pos!=index){
            return;
        }

        ListNode newnode=new ListNode(val);

        if(index==0){
            newnode.next=this.head;
            this.head=newnode;
            return;
        }

        prev.next=newnode;
        newnode.next=crr;

        
    }
    
    public void deleteAtIndex(int index) {
        if(this.head==null){
            return;
        }
        if(index==0){
            this.head=this.head.next;
            return;
        }


        int pos=0;
        ListNode crr=this.head,prev=null;

        while(crr!=null && pos<index){
            prev=crr;
            crr=crr.next;
            pos++;
        }
        if(crr==null){
            prev.next=null;
            return;
        }
        prev.next=crr.next;
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */