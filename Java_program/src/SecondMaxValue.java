import java.util.Scanner;

class Second{

    int max(int [] arr){
        int max=0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>max){
                max=arr[i];
            }
        }
        return max;
//        System.out.println(max);
    }
    int[] secondArrayMax(int [] arr){
        int firstMax=max(arr);
        int [] arr2=arr;
        for (int i = 0; i < arr2.length; i++) {
            if(firstMax==arr[i]){
                arr2[i]=Integer.MIN_VALUE;
            }
        }
       return arr2;
    }
    int secondMax(int [] arr3){
        int max=0;
        for (int i = 0; i < arr3.length; i++) {
            if(arr3[i]>max){
                max=arr3[i];
            }
        }
        return max;
    }

}
public class SecondMaxValue {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int [] arr=new int[7];
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter the element:"+(i+1));
            arr[i]=sc.nextInt();
        }
        Second s=new Second();
//        S.max(arr);
        int []ans=s.secondArrayMax(arr);
//        for (int i = 0; i < ans.length; i++) {
//            System.out.println(ans[i]);
//        }
       int answer=s.secondMax(ans);
        System.out.println(answer);
    }
}
