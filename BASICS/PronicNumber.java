import java.util.Scanner;

public class PronicNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n =sc.nextInt();
        for(int i=1;i<=n/2;i++){
            if(n == (i*(i-1))){
                System.out.println((i-1)+"*"+i);
                break;
            }
        }
    }
}
