import java.util.Scanner;
public class String_palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str,str1,rev="";
        System.out.println("Enter a String : ");
        str=sc.nextLine();
        str1=str;
        for(int i=str1.length();i>=0;i--){
             rev =rev+str1.charAt(i);

        }
        if(str==str1){
            System.out.println("The string is palindrome ");
        }else{
            System.out.println("The string is not palindrome");
        }
    }


}
