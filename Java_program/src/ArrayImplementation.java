public class ArrayImplementation {
    public static class QueueA{
        int f=-1;
        int r=-1;
        int size=0;
        int [] arr=new int[100];
        public void add(int val){
            if(size==arr.length-1){
                System.out.println("queue is full");
                return;

            }
            if(f==-1){
                f=r=0;
                arr[r]=val;
            } else{
                arr[++r]=val;
            }
            size++;

        }

        public int remove(){
            if(size==0){
                System.out.println("Queue is empty");
            }
            f++;
            size--;
            return arr[f-1];
        }

        public int peek(){
            return arr[f];
        }

        public void display(){
            if(size==0){
                System.out.println("Queue is empty");
            }
            for(int i=f;i<=r;i++){
                System.out.print(arr[i]+" ");
            }
            System.out.println();
        }

    }

    public static void main(String[] args) {
            QueueA q1=new QueueA();
            q1.add(1);
            q1.add(2);
        q1.add(3);
        q1.add(4);
        q1.add(5);
        q1.add(6);
        q1.display();
        q1.remove();
        q1.display();
        System.out.println(q1.peek());

    }
}
