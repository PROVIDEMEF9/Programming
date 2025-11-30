import java.util.Scanner;
public class Operator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1,num2,result;
        char op;
        System.out.print("Enter first number : ");
        num1= sc.nextInt();
        System.out.print("Enter second number : ");
        num2=sc.nextInt();
        System.out.println("Enter the operator \n + for addition \n - for substraction \n * for multiplication \n / for Division");
        op=sc.next().charAt(0);
        if(op=='+'){
            result = num1+num2;
            System.out.println("The addition of two numbers : "+result);

        } else if (op=='-') {
            result = num1-num2;
            System.out.println("The substraction of two numbers : "+result);
        } else if (op=='*') {
            result = num1*num2;
            System.out.println("The multiplication of two numbers : "+result);
        } else if (op=='/') {
            result = num1/num2;
            System.out.println("The division of two numbers : "+result);
        }
        else{
            System.out.println("Invalid Input");
        }
    }
}
