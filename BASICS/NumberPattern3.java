import java.util.Scanner;

public class NumberPattern3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        int x=1;
        int y;
        for(int i=1;i<=n;i++){
            if(i%2!=0){
                for(int j=1;j<=n;j++){
                    System.out.print(x+" ");
                    x++;
                }
            } else{
                y=x+n-1;
                for(int j=1;j<=n;j++){
                    System.out.print(y+" ");
                    y--;
                }
                x=x+n;
            }
            System.out.println();
        }
    }
}
