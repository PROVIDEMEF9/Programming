import java.util.Scanner;
public class EmirpNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        int num=n;
        boolean flag = true;
        int rev =0;
        for(int i=2;i<=n/2;i++){
            if(n%i==0){
                flag=false;
                break;
            }
        }
        if(flag) {

            while(n>0){
                rev = rev*10+n%10;
                n/=10;
            }
            for(int i=2;i<=rev/2;i++){
                if(rev%i==0){
                    flag = false;
                    break;
                }
            }
        }
        if(flag && rev!=num){
            System.out.println(num+" is a emirp number");
        } else{
            System.out.println(num+" is not a emirp number");
        }
    }
}
