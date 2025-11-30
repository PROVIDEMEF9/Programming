//Subtract the Product and Sum of Digits of an Integer
import java.util.Scanner;
public class Product_of_sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n,sub,product=1,Sum=0;
        System.out.print("Enter a number : ");
        n= sc.nextInt();
        while(n!=0){
            int rem =n%10;
            product=product*rem;
             Sum= Sum+rem;
            n=n/10;

        }
        System.out.println(product);
        System.out.println(Sum);
        sub=product-Sum;
        System.out.println(sub);
    }
}
