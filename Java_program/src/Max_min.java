import java.util.Scanner;
public class Max_min {
    static void mini(int x,int y,int z){
        if(x<y && x<z){
            System.out.println(x+" is lesser than other two numbers. ");

        } else if (y<x && y<z) {
            System.out.println(y+" is lesser than other two numbers.");
        }else{
            System.out.println(z+" is lesser than other two numbers.");
        }

    }

    static  void maxi(int x,int y,int z){
        if(x>y && x>z){
            System.out.println(x+" is greater than other two numbers. ");

        } else if (y>x && y>z) {
            System.out.println(y+" is greater than other two numbers.");
        }else{
            System.out.println(z+" is greater than other two numbers.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number = ");
        int a = sc.nextInt();
        System.out.println("Enter second number = ");
        int b = sc.nextInt();
        System.out.println("Enter third number = ");
        int c = sc.nextInt();
        mini(a, b, c);
        maxi(a, b, c);
    }
}
