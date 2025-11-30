import java.util.Scanner;
public class Product {

    static double mul(double num1,double num2){
        double product =num1*num2;
        return product;

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number :");
        double num1=sc.nextInt();
        System.out.println("Enter the second number :");
        double num2=sc.nextInt();
        System.out.println("The product of two numbers = "+ mul(num1,num2));

    }
}
