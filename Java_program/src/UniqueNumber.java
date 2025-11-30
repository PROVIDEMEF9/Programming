import java.util.Scanner;

class Unique{
    void uniqueNumber(int [] arr){
        for(int i=0;i<arr.length;i++){
            for (int j = i+1; j <arr.length ; j++) {
                if(arr[i]==arr[j]){
                    arr[j]=-1;
                    arr[i]=-1;
                }
            }
        }
        for (int i = 0; i <arr.length ; i++) {
            if(arr[i]>0){
                System.out.println(arr[i]);
            }
        }
    }

}
public class UniqueNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int [] arr=new int[7];
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter the element:"+(i+1));
            arr[i]=sc.nextInt();
        }
        Unique u=new Unique();
        u.uniqueNumber(arr);
    }
}
