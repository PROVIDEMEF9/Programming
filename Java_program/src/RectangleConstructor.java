import java.util.Scanner;
class Rectangle1{
    int length,breadth;

    Rectangle1(){
        this.length=4;
        this.breadth=5;
    }

    Rectangle1(int length,int breadth){
        this.length=length;
        this.breadth=breadth;
    }

    int area(){
       int ar=length* breadth;
       return ar;
    }

}
public class RectangleConstructor {
    public static void main(String[] args) {
        Rectangle1 rec= new Rectangle1();
        Rectangle1 rec1= new Rectangle1(2,5);
        System.out.println(rec.area());
        System.out.println(rec1.area());



    }
}
