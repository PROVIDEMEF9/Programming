import  java.util.Scanner;
public class SecondBiggest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number");
        int a = sc.nextInt();
        System.out.println("Enter second number");
        int b = sc.nextInt();
        System.out.println("Enter third number");
        int c= sc.nextInt();
        if(a>b && a>c){
            if(b>c)System.out.println(b+" is second biggest");
            else System.out.println((c+" is second biggest "));
        } else if(b>a && b>c){
            if(a>c)System.out.println(a+"is second biggest ");
            else System.out.println(c+" is second biggest");
        } else{
            if(b>a) System.out.println(b+ " is second biggest");
            else System.out.println(a+" is second biggest");
        }
    }
}
