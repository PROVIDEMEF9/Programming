import java.util.Scanner;

public class PrimePalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        int m=n;
        int pal=0;
        boolean flag =true;
        for(int i=2;i<=n/2;i++){
            if(n%i==0){
                flag = false;
                break;
            }
        }
        if(flag){
            while(n>0){
                pal=pal*10+n%10;
                n/=10;
            }
        }
        if(m==pal){
            System.out.println(pal+ " is prime palindome of "+m);
        } else {
            System.out.println(pal+ " is not a prime palindome of "+m);
        }
    }
}
