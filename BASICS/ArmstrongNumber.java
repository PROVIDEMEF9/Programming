import java.util.Scanner;
public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a num");
        int n = sc.nextInt();
        int temp=n;
        int count =0;
        while(n>0){
            count++;
            n/=10;
        }
        System.out.println("Length = "+count);
        n=temp;
        int sum =0;
        while(n>0){
            int d=n%10;
            int prod=1;
            for(int i=1;i<=count;i++){
                prod*=d;
            }
            sum+=prod;
            n/=10;
        }
        System.out.println("sum =  "+sum);
        if(sum ==temp){
            System.out.println("It is armsStrong");
        } else{
            System.out.println("It is not a armsStrong");
        }
    }
}
