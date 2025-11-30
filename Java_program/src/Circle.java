import java.util.Scanner;
public class Circle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the radius : ");
        double r=sc.nextDouble();
        double area =3.15*r*r;
        double peri = 2*3.15*r*r;
        System.out.println("The area of circle = "+area);
        System.out.println("The perimetere of circle = "+peri);
    }
}
