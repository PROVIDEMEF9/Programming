import java.util.Scanner;

public class HollowDiamond {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

            System.out.println("Enter a number");
            int n = sc.nextInt();
            int space = n-1;
            int stars=1;
            for(int i=1;i<=n;i++){
                for(int j =1;j<=space;j++){
                    System.out.print(" ");
                }
                for(int k=1;k<=stars;k++){
                    if(k==1||k==stars){
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }

                }
                System.out.println();
                space--;
                stars+=2;

            }
            space =1;
            stars=n+2;
            for(int i=1;i<n;i++){
                for(int j=1;j<=space;j++){
                    System.out.print(" ");
                }
                for(int k=1;k<=stars;k++){
                    if(k==1||k==stars){
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                }
                System.out.println();
                space++;
                stars-=2;
            }

    }
}
