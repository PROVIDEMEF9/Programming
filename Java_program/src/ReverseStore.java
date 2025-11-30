import java.util.Scanner;

public class ReverseStore {
   static void  reverse(int [] arr){
        int j= arr.length-1;
        int temp;
        for (int i = 0; i <arr.length ; i++) {
            if(i<j){
                temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;

            }
            j--;
        }
       for(int i=0;i<arr.length;i++){
           System.out.print(arr[i]+" ");
       }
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
        reverse(arr);
    }
}
