import java.util.Scanner;

public class AutomorphicRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int start = sc .nextInt();
        int end = sc.nextInt();
        for(int i =start;i<=end;i++){
            int n = i;
            int s=n*n;
            boolean flag=true;
            while(n>0){
                if((n%10)!=(s%10)){
                    flag = false;
                    break;
                }
                n/=10;
                s/=10;
            }
            if(flag){
                System.out.println(i);
            }

        }
    }
}
