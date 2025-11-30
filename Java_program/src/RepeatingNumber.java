import java.util.Scanner;

public class RepeatingNumber {
    static int firstRepeat(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if(arr[i]==arr[j]){
                    return arr[i];
                }
            }
        }
        return -1;
    }

    static int lastRepeat(int[]arr){
        int ans=0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if(arr[i]==arr[j]){
                    ans=arr[i];
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of an array:");
        int n= sc.nextInt();
        int [] arr=new int[n];
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter the element:"+(i+1));
            arr[i]=sc.nextInt();
        }
       int ans= firstRepeat(arr);
        System.out.println("The first repeating number = "+ans);
        System.out.println("The last repeating number = "+lastRepeat(arr));
    }
}
