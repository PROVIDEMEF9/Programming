import java.util.Scanner;
public class Perfect_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num,n,sum=0;
        System.out.println("Enter the number");
        num= sc.nextInt();
        n=num;
        for(int i=1;i<n;i++){
            if(n%i==0){
                sum=sum+i;

            }
        }
        System.out.println("The sum = "+sum);
        if(sum==num){
            System.out.println(num+" is a perfect number");
        }else{
            System.out.println(num+" is not a perfect number");
        }
    }
}
