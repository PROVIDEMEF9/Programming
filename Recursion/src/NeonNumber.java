import java.util.Scanner;

public class NeonNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        int sq=n*n;
        System.out.println(isNeon(n,sq,0));
    }

    public static boolean isNeon(int n,int sq, int sum){
        if(sq==0) return sum==n;
        sum=sum+sq%10;
        return isNeon(n,sq/10,sum);
    }
}
