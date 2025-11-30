import java.util.Scanner;
public class HCF {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int max,high=0;
        System.out.println("Enter a first number ");
        int n1= sc.nextInt();
        System.out.println("Enter second number");
        int n2=sc.nextInt();
        if(n1>n2){
             max=n1;
        }
        else {
            max=n2;
        }
        for(int i=1;i<=max;i++){
            if(n1%i==0 && n2%i==0){
                System.out.println("The common factor : "+i);
                if(high<i){
                    high=i;
                }
            }

        }
        System.out.println("The highest common factor : "+high);
    }
}
