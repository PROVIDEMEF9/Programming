//Take integer inputs till the user enters 0 and print the sum of all numbers (HINT: while loop)
import java.util.Scanner;
public class Sum_of_numbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum=0;
        System.out.println("To exit enter 0");
        while(true){
            System.out.println("Enter a number ");
            int n=sc.nextInt();
            if(n!=0){
                sum=sum+n;
                System.out.println("The sum = "+sum);
            } else {
                System.out.println("Thank you");
                break;
            }

        }

    }
}
