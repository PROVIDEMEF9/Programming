public class Stack {
    Node head=null;
    int count=0;

    public void push(Object ele){
        Node n =new Node(ele);
        if(head==null){
            head=n;
            count++;
            return ;
        }
        n.next=head;
        head=n;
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

    public static void main(String[] args) {
        Stack s= new Stack();
        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);
//
        System.out.println(s.peek());
        System.out.println(s.pop());
        s.display();
    }
}
