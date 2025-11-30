import java.util.Scanner;

public class NumberPattern11 {
    public static void main(String[] args) {
        System.out.println("Enter a number");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int space =n-1;
        for(int i=5;i>=1;i--){
            for(int j=1;j<=space;j++){
                System.out.print(" ");
            }
            for(int j=i;j<=5;j++){
                System.out.print(j);
            }
            System.out.println();
            space--;
        }
    }
}
