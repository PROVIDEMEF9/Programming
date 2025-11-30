import java.util.Scanner;
public class MethodPalin {
    int pal=0;
    int palin(int num){
        while(num!=0){
            int rem=num%10;
            pal=10*pal+rem;
            num=num/10;
        }
        return pal;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MethodPalin palindrome=new MethodPalin();
        System.out.println("Enter a number");
        int num= sc.nextInt();
        int n= palindrome.palin(num);
        if(num==n){
            System.out.println("This is palindrome number "+n);
        } else{
            System.out.println("It is not a palindrome number "+n);
        }
    }
}
