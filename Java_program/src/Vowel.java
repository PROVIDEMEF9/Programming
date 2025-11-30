//Java Program Vowel Or Consonant
import java.util.Scanner;
public class Vowel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Alphabet:");
        char alpha= sc.next().charAt(0);
        if(alpha=='a'||alpha=='e'||alpha=='i'||alpha=='o'||alpha=='u'||alpha=='A'||alpha=='E'||alpha=='I'||alpha=='O'||alpha=='U') {
            System.out.println("The alphabet " + alpha + " is vowel");
        }else{
            System.out.println("The alphabet " + alpha + " is consonant");
        }
    }
}
