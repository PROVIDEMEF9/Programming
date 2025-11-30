import java.util.Scanner;

import static java.util.Collections.swap;

public class Swapping {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number");
        int n1=sc.nextInt();
        System.out.println("Enter second number");
        int n2 = sc.nextInt();
        swap(n1,n2);
    }
      static  void swap(int n1, int n2){
        int temp =n1;
        n1=n2;
        n2=temp;
        System.out.println(n1+" "+n2);
      }
}
