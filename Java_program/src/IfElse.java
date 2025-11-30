import java.util.Scanner;
public class IfElse {
    public static void main(String[] args) {
        int N=50;
        if(N%2!=0){
            System.out.println("Weird");
        }
        else{
            if(N>=2 && N<5 ){
                System.out.println("Not weird");
            } if(N>=6 && N<20){
                System.out.println("Weird");
            }if(N>20 && N<=100){
                System.out.println("Not weird");
            }
        }
    }
}
