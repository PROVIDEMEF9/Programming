import java.util.Scanner;
public class Exception {
    public static void main(String[] args) throws ArithmeticException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter numerator");
        int num =sc.nextInt();
        System.out.println("Enter denumerator");
        int denum=sc.nextInt();
        try{
            int result=num/denum;
            System.out.println(result);
        }
        catch (ArithmeticException e){
            System.out.println(e);
        }
    }
}
