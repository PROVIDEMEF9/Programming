import java.util.Scanner;
public class MinElementArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] arr= new int[5];
        int min;
        System.out.println("Enter the elements into array");
        for(int i=0;i<5;i++){
            arr[i]= sc.nextInt();
        }
        min=arr[0];
        for(int i =1;i<5;i++){
            if(min>arr[i]){
                min=arr[i];
            }
        }
        System.out.println("The minimum element in  the array = "+min);
    }
}
