import java.util.Scanner;
public class Currency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rupees;
        System.out.print("Enter a rupees : ");
        rupees=sc.nextInt();
        float dollar = rupees*0.012f;
        System.out.println("The rupees in dollar after conversion : "+dollar);

    }
}
