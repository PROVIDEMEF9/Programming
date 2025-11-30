import java.util.Scanner;
public class Odd2 {
    static void oddEven(int n){
        if(n%2==0){
            System.out.println(n+" the number is even.");
        }else{
            System.out.println(n+"the number is odd.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number = ");
        int num = sc.nextInt();
        oddEven(num);


    }
}
