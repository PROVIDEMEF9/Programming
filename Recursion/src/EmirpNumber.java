import java.util.Scanner;

public class EmirpNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        System.out.println(isEmirp(n));

    }

    public static boolean isEmirp(int n){
        if(isPrime(n,n/2)){
            int rev = isReverse(n,0);
            if(isPrime(rev,rev/2)){
                return true;
            }
        }
        return false;
    }

    public static boolean isPrime(int n,int i){
        if(i==1) return true;
        if(n%i==0||n<=1) return false;
        return isPrime(n,i-1);
    }

    public static int isReverse(int n,int rev){
        if(n==0) return rev;
        rev=rev*10+n%10;
        return isReverse(n/10,rev);
    }
}
