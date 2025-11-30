import java.util.Scanner;
public class MethodFact {

int factorial(int num){
    int prod=1;
    for(int i =1;i<=num;i++){
        prod=prod*i;
    }
    return prod;
}

    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     MethodFact fc= new MethodFact();
        System.out.print("Enter a number : ");
        int num= sc.nextInt();
        int fact = fc.factorial(num);
        System.out.println(fact);
    }
}
