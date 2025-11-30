import java.util.Scanner;

public class EvenRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a range");
        int st = sc.nextInt();
        int end =sc.nextInt();
        range(st,end);

    }
    public static void range(int st,int end){
        if(st>end){
            return;
        }
        if(isEven(st)) System.out.println(st);
        range(st+1,end);
    }
    public static boolean isEven(int n){
        return n%2==0;
    }
}
