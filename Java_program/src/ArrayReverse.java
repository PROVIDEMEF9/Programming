import java.sql.SQLOutput;
import java.util.Scanner;
public class ArrayReverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        int [] arr=new int[5];
        System.out.print("Enter the number of inputs you want = ");
        n=sc.nextInt();
        System.out.println("Array before reverse.............");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Array after reverse.........");
        for(int i=n-1;i>=0;i--){
            System.out.print(arr[i]+" ");
        }
    }
}
