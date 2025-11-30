import java.util.Scanner;

public class E {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i =1;i<=n;i++){
            for(int j=1;j<=n;j++){
                int rem=n%2;

                if(i==1||j==1||i==n||i==(n/2)+rem){
                    System.out.print("*");
                }  else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
