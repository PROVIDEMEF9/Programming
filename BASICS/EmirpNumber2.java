import java.util.Scanner;

public class EmirpNumber2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a range");
        int s = sc.nextInt();
        int end = sc.nextInt();

        boolean flag;
        for(int i =s;i<=end;i++){
            int n =i;
            int num=i;
             flag = true;
             for(int j=2;j<=n/2;j++){
                 if(i%j==0){
                     flag=false;
                     break;
                 }
             }

             if(flag){
                 int rev =0;
                 while(n>0){
                     rev=rev*10+n%10;
                     n/=10;
                 }
                 for(int j=2;j<=rev/2;j++){
                     if(rev%j==0){
                         flag=false;
                         break;
                     }
                 }
                 if(flag && rev!=num){
                     System.out.println(i);
                 }
             }

        }

    }
}
