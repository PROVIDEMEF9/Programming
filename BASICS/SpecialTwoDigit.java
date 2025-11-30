import java.util.Scanner;

public class SpecialTwoDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a range");
        int start=sc.nextInt();
        int end =sc.nextInt();
        for(int i=start;i<=end;i++){
            int n=i;
            int sum=0;
            int prod=1;
            int add=0;
            while(n>0){
                int rem=n%10;
                sum+=rem;
                prod*=rem;
                n/=10;
            }
            add=sum+prod;
            if(add==i){
                System.out.println(i);
            }
        }
    }
}
