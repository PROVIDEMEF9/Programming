import java.util.Scanner;

public class PalindromeRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int start = sc.nextInt();
        int end = sc.nextInt();
        for(int i =start;i<=end;i++){
            int n = i;
            int pal=0;
            while(n>0){
                int rem =n%10;
                pal=pal*10+rem;
                n/=10;
            }
            if(pal==i){
                System.out.println(i);
            }
        }
    }
}
