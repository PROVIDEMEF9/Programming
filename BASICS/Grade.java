import jdk.swing.interop.SwingInterOpUtils;

import java.util.Scanner;

public class Grade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the marks of subject -1");
        int m1= sc.nextInt();
        System.out.println("Enter the marks of subject-2");
        int m2=sc.nextInt();
        System.out.println("Enter the marks of subject-3");
        int m3= sc.nextInt();
        System.out.println("Enter the marks of subject -4");
        int m4=sc.nextInt();
        System.out.println("Enter the marks of subject-5");
        int m5=sc.nextInt();
        System.out.println("Enter the marks of subject-6");
        int m6=sc.nextInt();
        int total=m1+m2+m3+m4+m5+m6;
        if(total>=500){
            System.out.println("top class");
        } else if(total>=480 && total<500){
            System.out.println("1st class");
        } else if(total>=360 && total<480){
            System.out.println("2nd class");
        } else if(total>=211 && total<360){
            System.out.println("3rd class");
        } else{
            System.out.println("failed");
        }

    }
}
