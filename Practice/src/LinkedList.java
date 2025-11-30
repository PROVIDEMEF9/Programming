public class LinkedList {
    Node head=null;
    Node tail=null;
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
        curr.next=n;
        tail=n;
        count++;
    }

    public int size(){
        return count;
    }
    public boolean isEmpty(){
        return count==0;
    }
    public void addFirst(Object ele){
        Node n= new Node(ele);
        n.next=head;
        head=n;
        count++;
    }
    public void addLast(Object ele){
        Node n =new Node(ele);
        tail.next=n;
        tail=n;
        count++;
    }
    public Object get(int index){
        if(index<0 || index<size()){
            throw new ArrayIndexOutOfBoundsException();
        }
        Node curr=head;
        for(int i=1;i<=index;i++){
            curr=curr.next;
        }
        return curr.ele;
    }

    public void addIndex(Object ele,int index){
        Node n = new Node(ele);
        if(index<0||index>size()){
            throw new ArrayIndexOutOfBoundsException();
        }
        if(index==0){
            addFirst(ele);
        }
        Node curr=head;
        for(int i=1;i<index;i++){
            curr=curr.next;
        }
        n.next=curr.next;
        curr.next=n;
        count++;

    }

    public void removeFirst(){
        head=head.next;
        count--;
    }
    public void remove(int index){
        if(index<0||index>size()){
            throw  new ArrayIndexOutOfBoundsException();
        }
        Node curr=head;
        for(int i=1;i<index;i++){
            curr=curr.next;
        }
        curr.next=curr.next.next;
        count--;

    }

    public void display(){
        Node curr=head;
        while(curr!=null){
            System.out.print(curr.ele+" ");
            curr=curr.next;
        }
    }


    public static void main(String[] args) {
        LinkedList l = new LinkedList();
        l.add(10);
        l.add(20);
        l.addFirst(5);
        l.addLast(30);
        l.add(40);
        l.add(50);
        l.remove(3);
        l.removeFirst();
        l.addIndex(30,2);

        System.out.println(l.size());

        l.display();
    }
}
