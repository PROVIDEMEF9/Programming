public class Queue {
    Node head=null;
    int count=0;

    public void add(Object ele){
        Node n = new Node(ele);
            if(head==null){
                head=n;
                count++;
                return;
            }
            Node curr=head;
            while(curr.next!=null){
                curr=curr.next;
            }
            curr.next=head;
            count++;

    }

    public int size(){
        return count;
    }
    public boolean isEmpty(){
        return count==0;
    }


    public Object peek(){
        Object key =head.ele;
        return key;
    }
    public Object pop(){
        Object key =head.ele;
        head=head.next;
        return key;
    }
    public void display(){
        Node curr=head;
        while(curr!=null){
            System.out.print(curr.ele+" ");
            curr=curr.next;
        }
    }
}
