import java.util.Scanner;
import java.lang.Exception;
class VowelException extends Exception {
    public String toString(){
        return "This is Vowel exception";
    }

    public String getMessage(){
        return "There should not be vowels";
    }

}

class BlankSpaceException extends Exception{
    public String toString(){
        return "This is blank space exception";
    }

    public String getMessage(){
        return "There should not be blank space";
    }
}

class ExitException extends Exception{
    public String toString(){
        return "This is exit exception";
    }

    public String getMessage(){
        return "There should not be X";
    }
}
public class TestException {

    static char vowels(char ch) throws VowelException{
        if(ch=='a'|| ch == 'e'||ch=='i'|| ch=='o' || ch=='u' ||ch=='A' || ch=='E' || ch=='I'|| ch=='O' || ch=='U'){
            throw new VowelException();
        }else {
            return 0;
        }
    }

    static char blankSpace(char ch) throws BlankSpaceException{
        if(ch==' '){
            throw new BlankSpaceException();
        }else {
            return 0;
        }
    }

    static  char exit(char ch) throws ExitException{
        if(ch=='X'){
            throw  new ExitException();
        } else {
            return ch;
        }
    }

    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

        System.out.println("Enter a character");
        char ch=sc.next().charAt(0);
        try{
            vowels(ch);
            blankSpace(ch);
            exit(ch);
            System.out.println("Valid Character "+ch);

        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        System.out.println("The end of code......");
    }
}
