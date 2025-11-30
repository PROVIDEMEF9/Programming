import java.util.Scanner;
public class Sumod {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum=0,even=0,odd=0;
        while(true){
            System.out.println("Enter a number");
            int num=sc.nextInt();
            if(num==0){
                break;
            } else if (num<0) {
                sum=sum+num;
                System.out.println("The sum of negative numbers = "+sum);
            } else if (num%2==0) {
                even=even+num;
                System.out.println("The sum of positive even numbers = "+even);
            } else if (num%2!=0){
                odd=odd+num;
                System.out.println("The sum of positive odd numbers = "+odd);
            }else{
                System.out.println("Enter valid input");
            }


        }
    }
}
