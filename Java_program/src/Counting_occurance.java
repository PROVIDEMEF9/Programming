import java.util.Scanner;
public class Counting_occurance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num,count=0;
        System.out.print("Enter a number : ");
        num =sc.nextInt();
        while(num!=0){
            int rem=num%10;
            if(rem==7){
                count++;
            }
            num=num/10;
        }
        System.out.println(count);
    }
}
