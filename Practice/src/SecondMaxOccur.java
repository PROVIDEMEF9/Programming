public class SecondMaxOccur {
    public static void main(String[] args) {
        String s1="javajja";
        String s2="";
        int max1=Integer.MIN_VALUE;
        char maxChar1=' ';
        int max2=Integer.MIN_VALUE;
        char maxChar2=' ';
        while(s1.length()>0){
            char ch =s1.charAt(0);
            s2=s1.replace(ch+"","");
            int occur=s1.length()-s2.length();
            if(max1<occur){
                max2=max1;
                max1=occur;
                maxChar2=maxChar1;
                maxChar1=ch;
            } else if(max2<occur && max1!=occur){
                max2=occur;
                maxChar2=ch;
            }
            s1=s2;
        }


        System.out.println(maxChar2+" = "+max2);
    }
}
