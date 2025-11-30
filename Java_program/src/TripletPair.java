import java.util.Scanner;

class TriPairs{
    void triplets(int [] arr,int target){
        int count=0,sum=0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                for (int k = j+1; k <arr.length ; k++) {
                    sum=arr[i]+arr[j]+arr[k];
                    if(sum==target){
                        count++;
                    }
                }
            }
        }
        System.out.println(count);
    }

}
public class TripletPair {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int [] arr=new int[5];
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter the element:"+(i+1));
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the target");
        int target=sc.nextInt();
         TriPairs tp=new TriPairs();
        tp.triplets(arr,target);
    }
}
