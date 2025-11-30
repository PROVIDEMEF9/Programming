import java.util.Scanner;
public class Pythagorus {

    boolean pytha(int a, int b,int c){
        int right=a*a+b*b;
        int left=c*c;
        if(right==left){
            return true;
        }else{
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value for A");
        int a = sc.nextInt();;
        System.out.println("Enter the value for B");
        int b= sc.nextInt();
        System.out.println("Enter the value for C");
        int c= sc.nextInt();
        Pythagorus py= new Pythagorus();
        System.out.println("The pythagorus number is "+py.pytha(a,b,c));
    }
}
