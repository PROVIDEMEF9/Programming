import java.sql.SQLOutput;
import java.util.Scanner;
public class Simple_interest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p;
        float r,t;
        System.out.print("Enter the principle : ");
        p=sc.nextInt();
        System.out.print("Enter the rate : ");
        r=sc.nextFloat();
        System.out.print("Enter the time : ");
        t=sc.nextFloat();
        float SI=(p*r*t)/100;
        System.out.println("The simple interest : "+SI);
    }
}
