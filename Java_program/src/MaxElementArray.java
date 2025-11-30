import java.sql.SQLOutput;
import java.util.Scanner;
public class MaxElementArray {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int [] arr= new int[5];
        int max;
        System.out.println("Enter the elements into array");
        for (int i = 0; i < 5; i++) {
            arr[i]= sc.nextInt();
        }
        max=arr[0];
        for (int i =1;i<5;i++){
            if(max<arr[i]){
                max=arr[i];
            }
        }
        System.out.println("The maximum element into array = "+max );
    }
}
