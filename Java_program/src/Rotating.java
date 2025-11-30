import java.util.Scanner;


public class Rotating {
    static void reverse(int []arr,int i,int j) {
        while (i<j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;j--;
        }
    }
    static void inPlaceRotate(int [] arr,int k){
        int n= arr.length;
        k=k%n;
        reverse(arr,n-k,n-1);
        reverse(arr,0,n-k-1);
        reverse(arr,0,n-1);

    }
    static int [] rotate(int []arr,int k){
        int n=arr.length;
        k=k%n;
        int j=0;
        int [] ans= new int[n];
        for (int i = n-k; i <n ; i++) {
            ans[j++]=arr[i];
        }
         return ans;
    }

    static void printArray(int [] arr){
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
        System.out.println("enter the number of rotations : ");
        int k= sc.nextInt();
        inPlaceRotate(arr,k);
        int [] newArr=rotate(arr,k);
        System.out.print("New array after rotation");
       printArray(arr);

    }


}
