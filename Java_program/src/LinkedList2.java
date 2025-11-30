public class LinkedList2 {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }
    }

    public static class Linkedlist{
        int size=0;
        Node head=null;
        Node tail =null;

        void insertAtEnd(int val){
            Node temp=new Node(val);
            if(head==null){
                head=temp;
                tail=temp;
                size++;
            }
            else{
                tail.next=temp;
                tail=temp;
                size++;
            }
        }

        void insertAtBeginning(int val){
            Node temp=new Node(val);
            if(head==null){
                head=temp;
                tail=temp;
                size++;
            }
            else{
                temp.next=head;
                head=temp;
                size++;
            }
        }

        void inserAt(int idx,int val){
            Node temp =new Node(val);
            Node t;
            if(idx==0){
                insertAtBeginning(val);
            } else if (idx==size) {
                insertAtEnd(val);
            } else{
                t=head;
                for(int i=1;i<=idx-1;i++){
                    t=t.next;
                }
                temp.next=t.next;
                t.next=temp;
                size++;
            }
        }

        void deleteAt(int idx){
            Node temp=head;
            for (int i = 1; i <=idx-1 ; i++) {
                temp=temp.next;
            }
            temp.next=temp.next.next;
            size--;
        }

        void display(){
            Node temp=head;
            while(temp!=null){
                System.out.print(temp.data+" ");
                temp=temp.next;
            }
        }
    }

    public static void main(String[] args) {
     Linkedlist list =new Linkedlist();
     list.insertAtEnd(1);
     list.insertAtEnd(2);
     list.insertAtEnd(3);
     list.insertAtEnd(4);
     list.display();
        System.out.println();
        System.out.println("Insert at the beginnig");
        list.insertAtBeginning(10);
        list.display();
        System.out.println();
        System.out.println("Insert at any index");
        list.inserAt(2,5);
        list.display();
        System.out.println("Delete  at any index");
        list.deleteAt(2);
        list.display();
    }
}
