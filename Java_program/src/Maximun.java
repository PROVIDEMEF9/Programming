//Take integer inputs till the user enters 0 and print the largest number from all.
import java.util.Scanner;
public class Maximun {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int max=1;
        while(true){
            System.out.print("Enter a number : ");
            int num=sc.nextInt();
            if(num!=0){
                if(num>max){
                    max=num;
                }
                System.out.println(max);
            }else{
                break;
            }

        }
    }
}
