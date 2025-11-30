import java.util.Scanner;

public class PrimePalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        isPrimePalindrome(n);

    }

    public static void isPrimePalindrome(int n){
        if(isPrime(n,n/2) && isPalindrome(n)){
            System.out.println(n+" is a prime palindrome");
        } else {
            System.out.println(n+" is  not a prime palindrome");
        }
    }
    public static boolean isPrime(int n,int i){
        if(i==1) return true;
        if(n<=1 ||n%i==0) return false;
        return isPrime(n,i-1);
    }

    public static boolean isPalindrome(int n){
        int rev =isReverse(n,0);
        return n==rev;
    }

    public static int isReverse(int n,int rev){
        if(n==0) return rev;
        rev=rev*10+n%10;
        return isReverse(n/10,rev);
    }
}
