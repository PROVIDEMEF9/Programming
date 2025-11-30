import java.util.Scanner;

public class StarPattern9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        int space=1;
        int stars=n;
        for(int i=1;i<=n;i++){
            for(int j =1;j<=space;j++){
                System.out.print(" ");
            }
            for(int k=1;k<=stars;k++){
                System.out.print("*");
            }
            System.out.println();
            space++;
            stars-=2;
        }
    }
}
