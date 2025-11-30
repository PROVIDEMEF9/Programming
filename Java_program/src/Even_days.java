import java.util.Scanner;
public class Even_days {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum=0;
        System.out.println("Enter the number of days in august");
        int days=sc.nextInt();
        for(int i=2;i<=days;i++){
            if(i%2==0){
                sum++;
            }
        }
        System.out.println("The number of days he can go out = "+sum);
    }
}
