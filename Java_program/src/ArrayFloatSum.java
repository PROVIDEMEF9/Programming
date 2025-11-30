import java.util.Scanner;
public class ArrayFloatSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float sum =0;
        float [] arr= new float[5];
        for(int i =0;i<5;i++){
            System.out.println("Enter the float value for "+(i+1));
            arr[i]= sc.nextFloat();
        }
        for(float element :arr){
            sum=sum+element;
        }
        System.out.println("The sum of float number = "+sum);
    }
}
