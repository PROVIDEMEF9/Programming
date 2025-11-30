public class Palindrome {
    public static void main(String[] args) {
        String s="Malayalam";

        if(isPalindrome(s)){
            System.out.println("Palindrome");
        } else{
            System.out.println("Not a palindrome");
        }
    }

    public static boolean isPalindrome(String s){
        s=s.toLowerCase();
        int i=0;
        int j=s.length()-1;
        while(i<j){
            if(s.charAt(i)!=s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
