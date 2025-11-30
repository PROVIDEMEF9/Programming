import java.util.Scanner;

public class Sorting0s1s {
  static void swap(int[]arr,int i,int j){
     int temp=arr[i];
     arr[i]=arr[j];
     arr[j]=temp;
  }

    static void zerosAndOnes(int [] arr){
      int n= arr.length;
      int left =0;
      int right=n-1;
      while(left<right){
          if(arr[left]==1 && arr[right]==0){
              swap(arr,left,right);
              left++;
              right--;
          }
          if(arr[left]==0){
              left++;
          }
          if(arr[right]==1){
              right--;
          }
      }
    }


//    static int count(int[] arr){
//        int count=0;
//        for (int i = 0; i < arr.length; i++) {
//            if(arr[i]==0){
//                count++;
//            }
//        }
//        System.out.println("the number of zeros "+count);
//        return count;
//    }
//     static void newArray(int []arr,int count){
//        for(int i=0;i<count;i++){
//            arr[i]=0;
//        }
//         for (int i = count; i < arr.length ; i++) {
//              arr[i]=1;
//         }
//     }

     static void printArray(int[]arr){
         System.out.println("the updated array");
         for (int i = 0; i < arr.length ; i++) {
             System.out.print(arr[i]+" ");
         }
     }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of an array:");
        int n= sc.nextInt();
        int [] arr=new int[n];
        System.out.println("Enter the element:");
        for (int i = 0; i < arr.length; i++) {
            arr[i]=sc.nextInt();
        }
//        int count=count(arr);
//        newArray(arr,count);
//        printArray(arr);
        zerosAndOnes(arr);
        printArray(arr);
    }
}
