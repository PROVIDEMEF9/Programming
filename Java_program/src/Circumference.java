import java.util.Scanner;
public class Circumference {
    static double circum(double rad){
     double result=2*3.14*rad;
     return result;
    }

    static double area(double rad){
        double area=3.14*rad*rad;
         return area;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the radius : ");
        double r= sc.nextInt();
        System.out.println("The circumference of circle : "+circum(r));
        System.out.println("The area of circle : "+area(r));
    }
}
