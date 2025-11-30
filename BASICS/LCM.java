import java.util.Scanner;

public class LCM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int a= sc.nextInt();
        int b=sc.nextInt();
        int max = a>b?a:b;
        for(int i=1;i<=max;i++){
            int mul=max*i;
            if((mul%a==0)&&(mul%b==0)){
                System.out.println(mul);
                break;

            }
        }

    }
}
