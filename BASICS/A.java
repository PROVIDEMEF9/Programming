import java.util.Scanner;

public class A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        for(int i=1;i<=n;i++){
            if(i==1){
                for(int j=1;j<=(n/2)+1;j++){
                    if(j!=1&&j!=(n/2)+1){
                        System.out.print("*");
                    } else{
                        System.out.print(" ");
                    }
                }
            } else{
                for(int j=1;j<=(n/2)+1;j++){
                    if(j==1||j==(n/2)+1|| i==(n/2)+1){
                        System.out.print("*");
                    } else{
                        System.out.print(" ");
                    }
                }
            }
//            if(i==(n/2)+1){
//                for(int j=1;j<=(n/2)+1;j++){
//                    if(j==1||j==(n/2)+1){
//                        System.out.print(" ");
//                    } else{
//                        System.out.print("*");
//                    }
//                }
//            }
            System.out.println();
        }
    }
}
