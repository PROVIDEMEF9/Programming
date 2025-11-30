public class ArrayList {
    Object [] o =new Object[10];
    int count=0;

    public void add(Object ele){
        if(count>=o.length) increase();
         o[count]=ele;
         count++;
    }
    public void increase(){
        Object [] a =new Object[o.length+5];
        for(int i=0;i<o.length;i++){
            a[i]=o[i];

        }
        o=a;
    }

    public int size(){
        return count;
    }
    public boolean isEmpty(){
        return count==0;
    }

    public void set(Object ele,int index){
        if (index < 0 || index > size()) {
            throw  new ArrayIndexOutOfBoundsException();
        }
        o[index]=ele;
    }

    public Object get(int index){
        if (index < 0 || index > size()) {
            throw  new ArrayIndexOutOfBoundsException();
        }
        return o[index];
    }

    public void addIndex(Object ele,int index){
        if (index < 0 || index > size()) {
            throw  new ArrayIndexOutOfBoundsException();
        }
        if(count>=o.length){
            increase();
        }
        int i=size();
        while(i>index){
            o[i]=o[i-1];
            i--;
        }
        o[index]=ele;
        count ++;
    }

    public void remove(int index){
        if (index < 0 || index > size()) {
            throw  new ArrayIndexOutOfBoundsException();
        }
        int i=index;
        while(i<size()-1){
            o[i]=o[i+1];
            i++;
        }
        o[size()-1]=null;
        count--;
    }

    public void display(){
        for(int i=0;i<size();i++){
            System.out.println(get(i));
        }
    }



}
