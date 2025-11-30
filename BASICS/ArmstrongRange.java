import java.util.Scanner;

public class ArmstrongRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a range");
        int start = sc.nextInt();
        int end = sc.nextInt();
        for(int i=start;i<=end;i++){
            int n =i;
            int sum=0;
            int len =(n+"").length();
            while(n>0){
                int rem =n%10;
                sum=sum+(int)Math.pow(rem,len);
                n/=10;

            }
            if(sum==i){
                System.out.println(i+" is a armstrong");
            }
        }
    }
}
