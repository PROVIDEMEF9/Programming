import java.util.Scanner;
public class Square {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the side of square");
        double a=sc.nextDouble();
        double peri =4*a;
        System.out.println("The perimeter = "+peri);
    }
}
