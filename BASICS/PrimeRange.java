import java.util.Scanner;

public class PrimeRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int start = sc.nextInt();
        int end = sc.nextInt();
        for(int i=start;i<=end;i++){
            int n=i;
            boolean flag =true;
            for(int j=2;j<=i/2;j++){
                if(n%j==0){
                    flag = false;
                    break;
                }
            }
            if(flag){
                System.out.println(i);
            }

        }
    }
}
