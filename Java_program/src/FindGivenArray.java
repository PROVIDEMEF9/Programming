import java.util.Scanner;
public class FindGivenArray {
    public static void main(String[] args) {
        int num,flag=0;
        Scanner sc = new Scanner(System.in);
        int [] arr= new int[5];
        for(int i=0;i<5;i++){
            System.out.println("Enter the value of "+(i+1));
            arr[i]=sc.nextInt();
        }
        System.out.print("Enter the number you want to find = ");
        num=sc.nextInt();
        for(int element:arr){
            if(element==num){
                flag=1;
                break;
            }else{
                flag=0;
            }
        }
        if(flag==1){
            System.out.println("The element is present in the array "+num);
        }else{
            System.out.println("The element is not present in the array "+num);
        }
    }
}
