import java.util.Scanner;
public class PositiveOdd {
    public static void main(String[] args) {
        Scanner  sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int num =sc.nextInt();
        if(num>0 && num%2==0){
            num=num+2;
            System.out.println(num +" is positive even");
        } else if(num<0 && num%2!=0){
            num=num+2;
            System.out.println(num+" is negative odd ");
        } else{
            System.out.println(num+" same as number");
        }
    }
}
