import java.util.Scanner;

public class SumOfNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n= sc.nextInt();
        System.out.println(sumOfNumber(n,0));

    }
    public static int sumOfNumber(int n,int sum){
        if(n==0) return sum;
        sum=sum+n%10;
        return sumOfNumber(n/10,sum);
    }
}
