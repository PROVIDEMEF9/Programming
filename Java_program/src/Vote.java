import java.util.Scanner;
public class Vote {

    static void eligibility(int age){
        int umar = age;
        if(umar>=18){
            System.out.println("you are eligible to vote");
        } else {
            System.out.println("you are not eligible");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age : ");
        int age =sc.nextInt();
        eligibility(age);


    }
}
