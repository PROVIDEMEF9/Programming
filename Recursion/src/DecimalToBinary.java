import java.util.Scanner;

public class DecimalToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        System.out.println(isBinary(n,1,0));

    }

    public static int isBinary(int n,int i,int dec){
        if(n==0) return dec;
        dec=dec+n%2*i;
        return isBinary(n/2,i*10,dec);
    }
}
