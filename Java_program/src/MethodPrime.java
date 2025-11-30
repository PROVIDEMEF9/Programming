import com.sun.jdi.PathSearchingVirtualMachine;

import java.util.Scanner;
public class MethodPrime {

  void prime(int a,int b){
      int flag=1,i,j;
        for( i=a;i<b;i++){
            for(j=2;j<i/2;j++){

              if(i%j==0){
               flag=0;
               break;
              }


            }

        }
      if(flag==1){
          System.out.println(i);
      }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MethodPrime pri=new MethodPrime();
        System.out.println("Enter the value for A");
        int a = sc.nextInt();;
        System.out.println("Enter the value for B");
        int b= sc.nextInt();
        pri.prime(a,b);
    }
}
