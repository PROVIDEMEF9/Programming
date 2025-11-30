public class LLImplementationOfQueue {

    public static class Node{
        int val;
        Node next;
        Node(int val){
            this.val =val;
        }
    }

    public static class QueueLL{
        Node head=null;
        Node tail=null;
        int size=0;
        public void add(int val){
            Node temp=new Node(val);
            if(size==0){
                head=tail=temp;
            } else{
                tail.next=temp;
                tail=temp;
            }
            size++;
        }
        public int remove(){
            if(size==0){
                System.out.println("Queue is empty!");
                return -1;
            }
            int x=head.val;
            head=head.next;
            size--;
            return x;

        }

        public int peek(){
            return head.val;
        }

        public void display(){
            Node temp= head;
            while(temp!=null){
                System.out.print(temp.val + " ");
                temp=temp.next;
            }
        }
    }
    public static void main(String[] args) {
        QueueLL q1= new QueueLL();
        q1.add(1);
        q1.add(2);
        q1.add(3);
        q1.add(4);
        q1.display();
        

    }
}
