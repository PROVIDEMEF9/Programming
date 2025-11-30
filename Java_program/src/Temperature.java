import java.util.Scanner;
public class Temperature {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        float tempC,tempF;
        System.out.print("Enter the temperature in celcius : ");
        tempC = sc.nextFloat();
        tempF=(tempC*9/5)+32;
        System.out.println(tempF);
    }
}
