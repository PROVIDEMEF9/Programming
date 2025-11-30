import java.util.Scanner;
public class ArrayCalculate {
    public static void main(String[] args) {
        int sum=0,avg,n;
        int [] marks = new int[5];
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of inputs = ");
        n=sc.nextInt();
        for(int i =0;i<n;i++){
            System.out.print("Enter the marks of physics for student "+(i+1));
            marks[i]=sc.nextInt();
        }
        for(int ele:marks){
            sum=sum+ele;
        }
        avg=sum/n;
        System.out.println("The average marks of all the student in physics ="+avg);
    }
}
