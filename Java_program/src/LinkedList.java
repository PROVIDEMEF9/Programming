public class LinkedList {
    public static  class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }
    }
    public static void main(String[] args) {
        Node n1 = new Node(3);
        Node n2 =new Node(4);
        Node n3 = new Node(5);
        Node  n4= new Node(6);
        n1.next=n2;
        n2.next=n3;
        n3.next=n4;
        Node temp=n1;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }
}
