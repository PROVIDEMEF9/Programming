import java.util.Scanner;
public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int num = sc.nextInt();
        int rev =0;
        int m=num;
        while(num>0){
            int rem = num%10;
            rev =rev*10+rem;
            num/=10;
        }
        if(rev == m){
            System.out.println(rev +" is a palindrome number");
        } else{
            System.out.println(rev +" is  not a palindrome number");
        }

    }
}
