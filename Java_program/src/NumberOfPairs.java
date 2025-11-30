import java.util.Scanner;

class Pairs{
    void numberPairs(int []arr,int target){
    int count=0,sum=0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1;j < arr.length;j++) {
                sum=arr[i]+arr[j];
                if(sum==target){
                    count++;
                }
            }
        }
        System.out.println(count);
    }
}
public class NumberOfPairs {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int [] arr=new int[6];
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter the element:"+i+1);
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the target");
        int target=sc.nextInt();
        Pairs p=new Pairs();
        p.numberPairs(arr,target);
    }

}
