import java.util.Scanner;
public class Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a,b;
        System.out.print("Enter two number :");
        a=sc.nextDouble();
        b=sc.nextDouble();
        double sum = a+b;
        System.out.println(sum);
    }
}
