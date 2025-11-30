import java.util.Scanner;

public class StarPattern5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n =sc.nextInt();
        int space =n-1;
        int stars=1;
        for(int i =1;i<=n;i++){
            for(int j =1;j<=space;j++){
                System.out.print(" ");
            }
            for(int k =1;k<=stars;k++){
                System.out.print("*");
            }
            System.out.println();
            space--;
            stars++;

        }
    }
}
