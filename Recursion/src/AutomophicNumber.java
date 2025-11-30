import java.util.Scanner;

public class AutomophicNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        int sq=n*n;
        System.out.println(isAutomorphic(n,sq));
    }
    public static boolean isAutomorphic(int n,int sq){
        if(n==0) return true;
        if(n%10!=sq%10) return false;
        return isAutomorphic(n/10,sq/10);
    }
}
