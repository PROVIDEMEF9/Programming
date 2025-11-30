import java.util.Scanner;

public class PrimePalindrome2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a range");
        int s= sc.nextInt();
        int e=sc.nextInt();
        for(int i=s;i<=e;i++){
            int n=i;
            int m=n;
            boolean flag = true;
            int pal=0;
            for(int j =2;j<=n/2;j++){
                if(n%j==0){
                    flag = false;
                    break;
                }
            }
            if(flag ){
                while(n>0){
                    pal=pal*10+n%10;
                    n/=10;
                }
            }
            if(pal==m){
                System.out.println(i);
            }
        }
    }
}
