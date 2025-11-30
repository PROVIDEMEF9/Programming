import java.util.Scanner;

public class StarPattern7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n =sc.nextInt();
        int space =n-1;
        int count=1;
        for(int i=1;i<=n;i++) {
            for (int j = 1; j <= space; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= count; k++) {
                if (k==1 || i == n || k==count) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");

                }
            }
            System.out.println();
            space--;
            count+=2;
        }

    }
}
