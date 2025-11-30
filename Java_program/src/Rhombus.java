import java.util.Scanner;
public class Rhombus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double d1,d2,a;
        System.out.print("Enter the diagonal 1 : ");
        d1=sc.nextDouble();
        System.out.print("Enter the diagonal 2 : ");
        d2=sc.nextDouble();
        System.out.println("Enter the side :");
        a=sc.nextDouble();
        double area=1.0/2.0*d1*d2;
        double peri = 4*a;
        System.out.println("The area of Rhombus = "+area);
        System.out.println("The perimeter of rhombus = "+peri);

    }
}
