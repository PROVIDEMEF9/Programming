public class Palindrome {
static boolean palindromeStrings(String str){
    String s=str;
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

    public static void main(String[] args) {
        String str="abba";
        int count=0;
        //boolean flag=false;
        for (int i = 0; i <str.length() ; i++) {
            for (int j = i+1; j <=str.length() ; j++) {
                System.out.print(str.substring(i,j) + " ");
                if(palindromeStrings(str.substring(i,j))==true){
                    count++;
                }
            }
        }

        System.out.println(count);
    }
}
