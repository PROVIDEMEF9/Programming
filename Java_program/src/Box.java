class Box1{
    double length,breadth;
    void setDim(double l,double b){
        length=l;
        breadth=b;
    }
    double returnValues(){
        return length*breadth;
    }
}
public class Box {
    public static void main(String[] args) {
        Box1 mybox=new Box1();
        mybox.setDim(10,12);
        System.out.println("The area = "+mybox.returnValues());
    }
}
