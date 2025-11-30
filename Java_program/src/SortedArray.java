import java.util.Scanner;
public class SortedArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] arr= new int[5];
        int flag=0,sort;
        System.out.println("Enter the elements into array ");
        for(int i =0;i<5;i++){
            arr[i]= sc.nextInt();
        }
        sort=arr[0];
        for(int i=1;i<5;i++){
            if(sort>arr[i]){
                flag=1;
            }else{
                sort=arr[i];
            }
        }
        if(flag==1){
            System.out.println("The array is not sorted");
        }else{
            System.out.println("The array is sorted");
        }

    }
}
