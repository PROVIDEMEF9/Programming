import java.util.Scanner;

public class NumberPattern7 {
    public static void main(String[] args) {
        System.out.println("Enter a number");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int space =0;
        for(int i=n;i>=1;i--){
            for(int j=1;j<=space;j++){
                System.out.print(" ");
            }
            for(int j=i;j>=1;j--){
                System.out.print(j);
            }
            space++;
            System.out.println();
        }
    }
}
