import java.util.Scanner;
public class Equilateral_Triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a;
        System.out.print("Enter the number : ");
        a= sc.nextDouble();
        double area = (1.0/2.0)*Math.sqrt(3.0)*a*a;
        double peri = 3*a;
        System.out.println("The area of equilateral triangle : "+area);
        System.out.println("The perimeter of equilater triangle : "+peri);
    }
}
