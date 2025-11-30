public class MaxOccurChar {
    public static void main(String[] args) {
        String s1="jspiders";
        String s2="";
        int max=Integer.MIN_VALUE;
        char maxChar=' ';
        while(s1.length()>0){
            char ch =s1.charAt(0);
            s2=s1.replace(ch+"","");
            int occur=s1.length()-s2.length();
            if(max<occur){
                max=occur;
                maxChar=ch;
            }
            s1=s2;
        }

        System.out.println(maxChar+" = "+max);
    }
}
