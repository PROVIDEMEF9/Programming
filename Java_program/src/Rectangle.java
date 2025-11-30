import java.util.Scanner;
public class Rectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double len,breadth;
        System.out.print("Enter the length : ");
        len = sc.nextDouble();
        System.out.print("Enter the breadth : ");
        breadth=sc.nextDouble();
        double area= len*breadth;
        double peri= 2*(len+breadth);
        System.out.println("The perimeter of rectangle : "+peri);
        System.out.println("The area rectangle : "+area);

    }
}
