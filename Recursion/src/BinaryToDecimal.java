import java.util.Scanner;

public class BinaryToDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        System.out.println(isDecimal(n,0,0));

    }
    public static int isDecimal(int n,int i,int dec){
        if(n==0) return dec;
        dec= dec+n%10*(int)Math.pow(2,i);
        return isDecimal(n/10,i+1,dec);
    }
}
