import java.util.Scanner;
public class Armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num,rem,arms=0,n;
        System.out.println("Enter a number");
        num=sc.nextInt();
        n=num;
        while(n!=0){
            rem=n%10;
            arms =arms+rem*rem*rem;
            n=n/10;
        }
        System.out.println(arms);
        if(arms==num){
            System.out.println("It is a armstrong number");
        }
        else{
            System.out.println("It is not a armstrong number");
        }
    }
}
