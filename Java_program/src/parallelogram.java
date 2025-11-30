import java.util.Scanner;
public class parallelogram {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        double b,h;
        System.out.print("Enter the height : ");
        h=sc.nextDouble();
        System.out.print("Enter the breath : ");
        b=sc.nextDouble();
        double area = b*h;
        double peri = 2*(b+h);
        System.out.println("The perimeter of parallelogram : "+peri);
        System.out.println("The area parallelogram : "+area);
    }
}
