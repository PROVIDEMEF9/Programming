import java.util.Scanner;
public class Prime {
    static void prime(int n){
        for(int i=2;i<n/2;i++){
          if(n%i==0){
              System.out.println("It is not a prime number");
              break;
            }else{
              System.out.println("it is a prime number");
              break;
          }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        prime(num);
    }
}
