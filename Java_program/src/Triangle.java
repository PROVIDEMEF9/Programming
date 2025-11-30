import  java.util.Scanner;
public class Triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double h,b;
        System.out.print("Enter the height : ");
        h=sc.nextDouble();
        System.out.print("Enter the breath : ");
        b=sc.nextDouble();
        double area = 1.0/2.0*(h*b);
        System.out.println("Area of triangle : "+area);
    }

}
