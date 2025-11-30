import java.util.Scanner;

public class PerfectNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(isPerfect(n,1,0));
    }

    public static boolean isPerfect(int n,int i,int sum){
        if(i>n/2) return n==sum;
        if(n%i==0) sum+=i;
        return isPerfect(n,i+1,sum);
    }
}
