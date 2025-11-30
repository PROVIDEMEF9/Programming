import java.util.Scanner;
class Circle1{
    double result;

     Circle1(){
        System.out.println("This is a circle");
    }

    public double area( double rad){
        result=3.14*rad*rad;
        return result;
    }

}


class Cylinder3 extends  Circle1{
      Cylinder3(){
         System.out.println("This is a cylinder");
     }

     public double area(double rad,double h){
         super.result=2*3.14*h*rad+2*3.14*rad*rad;
         return result;
     }

}

public class Inheritance1 {
    public static void main(String[] args) {
        Circle1 c = new Circle1();
        Cylinder3 cy = new Cylinder3();
        double a=c.area(2.3);
        System.out.println("The area of circle =  "+a);
        double ar=cy.area(2.3,4);
        System.out.println("The area of cylinnder = "+ar);

    }
}
